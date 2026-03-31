package dao;

import entity.Booking;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // ================= CREATE BOOKING =================
    public int createBooking(int userId, int pcId, int hours, String startTime) {
        final String sql = """
                INSERT INTO bookings(user_id, pc_id, hours, start_time, status)
                VALUES (?, ?, ?, ?, 'SERVING')
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, userId);
            ps.setInt(2, pcId);
            ps.setInt(3, hours);
            ps.setString(4, startTime);

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    // ================= GET BOOKING BY ID =================
    public Booking getById(int bookingId) {
        final String sql = "SELECT * FROM bookings WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Booking b = new Booking();
                b.setBookingId(rs.getInt("booking_id"));
                b.setUserId(rs.getInt("user_id"));
                b.setPcId(rs.getInt("pc_id"));
                b.setHours(rs.getInt("hours")); // fix
                b.setStartTime(rs.getString("start_time"));
                b.setEndTime(rs.getString("end_time"));
                b.setTotalCost(rs.getDouble("total_cost"));
                b.setStatus(rs.getString("status"));
                return b;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= FINISH SESSION =================
    public void finishBooking(int bookingId, String endTime, double totalCost) {
        final String sql = """
                UPDATE bookings
                SET end_time=?, total_cost=?, status='COMPLETED'
                WHERE booking_id=?
                """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, endTime);
            ps.setDouble(2, totalCost);
            ps.setInt(3, bookingId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(int bookingId, String status) {
        final String sql = "UPDATE bookings SET status=? WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, bookingId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Booking> getBookingsByStatus(String status) {
        List<Booking> list = new ArrayList<>();
        final String sql = "SELECT * FROM bookings WHERE status=? ORDER BY booking_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Booking b = new Booking();
                b.setBookingId(rs.getInt("booking_id"));
                b.setUserId(rs.getInt("user_id"));
                b.setPcId(rs.getInt("pc_id"));
                b.setHours(rs.getInt("hours"));
                b.setStartTime(rs.getString("start_time"));
                b.setEndTime(rs.getString("end_time"));
                b.setTotalCost(rs.getDouble("total_cost"));
                b.setStatus(rs.getString("status"));
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        final String sql = "SELECT * FROM bookings ORDER BY booking_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Booking b = mapResultSetToBooking(rs);
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    private Booking mapResultSetToBooking(ResultSet rs) throws Exception {
        Booking b = new Booking();
        b.setBookingId(rs.getInt("booking_id"));
        b.setUserId(rs.getInt("user_id"));
        b.setPcId(rs.getInt("pc_id"));
        b.setHours(rs.getInt("hours"));
        b.setStartTime(rs.getString("start_time"));
        b.setEndTime(rs.getString("end_time"));
        b.setTotalCost(rs.getDouble("total_cost"));
        b.setStatus(rs.getString("status"));
        return b;
    }
}
