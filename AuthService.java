package com.reservation;
import java.sql.*;
public class AuthService {
    public boolean login(String username,String password) throws SQLException {
        String sql="SELECT password_hash FROM users WHERE username=?";
        try(Connection con=Database.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,username.trim());
            try(ResultSet rs=ps.executeQuery()) {
                return rs.next() && rs.getString("password_hash").equals(Database.hashPassword(password));
            }
        }
    }
    public void register(String username,String password) throws SQLException {
        String sql="INSERT INTO users(username,password_hash) VALUES(?,?)";
        try(Connection con=Database.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,username.trim()); ps.setString(2,Database.hashPassword(password)); ps.executeUpdate();
        }
    }
}
