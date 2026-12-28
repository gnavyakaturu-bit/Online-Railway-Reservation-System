package com.reservation;
import java.sql.*;
import java.util.UUID;
public class ReservationDAO {
    public String book(Reservation r) throws SQLException {
        String pnr="OIB"+UUID.randomUUID().toString().replace("-","").substring(0,10).toUpperCase();
        String sql="INSERT INTO reservations(pnr,passenger_name,train_number,train_name,class_type,journey_date,source_station,destination_station,booked_by,status) VALUES(?,?,?,?,?,?,?,?,?,'BOOKED')";
        try(Connection con=Database.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,pnr); ps.setString(2,r.getPassengerName()); ps.setString(3,r.getTrainNumber()); ps.setString(4,r.getTrainName()); ps.setString(5,r.getClassType()); ps.setString(6,r.getJourneyDate()); ps.setString(7,r.getSourceStation()); ps.setString(8,r.getDestinationStation()); ps.setString(9,r.getBookedBy()); ps.executeUpdate();
        }
        return pnr;
    }
    public Reservation findByPnr(String pnr) throws SQLException {
        try(Connection con=Database.getConnection(); PreparedStatement ps=con.prepareStatement("SELECT * FROM reservations WHERE pnr=?")) {
            ps.setString(1,pnr.trim().toUpperCase());
            try(ResultSet rs=ps.executeQuery()) {
                if(!rs.next()) return null;
                return new Reservation(rs.getString("pnr"),rs.getString("passenger_name"),rs.getString("train_number"),rs.getString("train_name"),rs.getString("class_type"),rs.getString("journey_date"),rs.getString("source_station"),rs.getString("destination_station"),rs.getString("booked_by"),rs.getString("status"));
            }
        }
    }
    public boolean cancel(String pnr,String username) throws SQLException {
        String sql="UPDATE reservations SET status='CANCELLED' WHERE pnr=? AND booked_by=? AND status='BOOKED'";
        try(Connection con=Database.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,pnr.trim().toUpperCase()); ps.setString(2,username); return ps.executeUpdate()==1;
        }
    }
}
