package com.reservation;
import java.sql.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
public final class Database {
    private static final String URL = "jdbc:sqlite:reservation.db";
    private Database() {}
    public static Connection getConnection() throws SQLException { return DriverManager.getConnection(URL); }
    public static void initialize() {
        String users = "CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT NOT NULL UNIQUE, password_hash TEXT NOT NULL)";
        String bookings = "CREATE TABLE IF NOT EXISTS reservations (id INTEGER PRIMARY KEY AUTOINCREMENT, pnr TEXT NOT NULL UNIQUE, passenger_name TEXT NOT NULL, train_number TEXT NOT NULL, train_name TEXT NOT NULL, class_type TEXT NOT NULL, journey_date TEXT NOT NULL, source_station TEXT NOT NULL, destination_station TEXT NOT NULL, booked_by TEXT NOT NULL, status TEXT NOT NULL DEFAULT 'BOOKED')";
        try (Connection con=getConnection(); Statement st=con.createStatement()) {
            st.execute(users); st.execute(bookings);
            try (PreparedStatement ps=con.prepareStatement("INSERT OR IGNORE INTO users(username,password_hash) VALUES(?,?)")) {
                ps.setString(1,"admin"); ps.setString(2,hashPassword("admin123")); ps.executeUpdate();
            }
        } catch(SQLException ex) { throw new RuntimeException("Database initialization failed: "+ex.getMessage(),ex); }
    }
    public static String hashPassword(String password) {
        try {
            byte[] bytes=MessageDigest.getInstance("SHA-256").digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder out=new StringBuilder();
            for(byte b:bytes) out.append(String.format("%02x",b));
            return out.toString();
        } catch(NoSuchAlgorithmException ex) { throw new IllegalStateException(ex); }
    }
}
