package dao;

import entity.Order;
import entity.RevenueReport;
import entity.TopItemReport;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    // =========================
    // TẠO ORDER
    // =========================
    public int createOrder(int bookingId, int userId) {

        final String sql = """
                INSERT INTO orders(booking_id, user_id, status, total_amount)
                VALUES(?, ?, 'PENDING', 0)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, bookingId);
            ps.setInt(2, userId);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    // =========================
    // UPDATE TOTAL ORDER
    // =========================
    public void updateTotalAmount(int orderId, double amount) {

        final String sql = """
                UPDATE orders
                SET total_amount = total_amount + ?
                WHERE order_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, orderId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // LẤY LỊCH SỬ ORDER
    // =========================
    public List<Order> getOrderHistoryByUser(int userId) {

        List<Order> list = new ArrayList<>();

        final String sql = """
                SELECT order_id, booking_id, user_id, status, total_amount
                FROM orders
                WHERE user_id = ?
                ORDER BY order_id DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order order = new Order(
                        rs.getInt("order_id"),
                        rs.getInt("booking_id"),
                        rs.getInt("user_id"),
                        rs.getString("status"),
                        rs.getDouble("total_amount"),
                        rs.getString("created_at")
                );
                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Order> getOrdersWithItemsByBookingId(int bookingId) {
        List<Order> list = new ArrayList<>();
        final String sql = """
                SELECT oi.order_id, s.name AS service_name, oi.quantity, (s.price * oi.quantity) AS total, o.status
                FROM order_items oi
                JOIN services s ON oi.service_id = s.service_id
                JOIN orders o ON oi.order_id = o.order_id
                WHERE o.booking_id = ?
                ORDER BY oi.order_id ASC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("order_id"));
                o.setServiceName(rs.getString("service_name")); // cần thêm field serviceName trong entity.Order
                o.setQuantity(rs.getInt("quantity"));           // cần thêm field quantity
                o.setTotalAmount(rs.getDouble("total"));
                o.setStatus(rs.getString("status"));
                list.add(o);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateStatus(int orderId, String newStatus) {
        final String sqlGet = "SELECT * FROM orders WHERE order_id=?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false); // bắt đầu transaction

            //  Lấy order
            Order order = null;
            try (PreparedStatement ps = con.prepareStatement(sqlGet)) {
                ps.setInt(1, orderId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        order = new Order();
                        order.setOrderId(rs.getInt("order_id"));
                        order.setStatus(rs.getString("status"));
                    }
                }
            }

            if (order == null) {
                System.out.println("Order not found!");
                return;
            }

            // Nếu PENDING -> PREPARING thì trừ kho
            if ("PENDING".equals(order.getStatus()) && "PREPARING".equals(newStatus)) {
                final String sqlItems = "SELECT * FROM order_items WHERE order_id=?";
                try (PreparedStatement psItems = con.prepareStatement(sqlItems)) {
                    psItems.setInt(1, orderId);
                    try (ResultSet rsItems = psItems.executeQuery()) {
                        while (rsItems.next()) {
                            int serviceId = rsItems.getInt("service_id");
                            int qty = rsItems.getInt("quantity");

                            // Kiểm tra stock trước
                            final String sqlStock = "SELECT stock FROM services WHERE service_id=?";
                            try (PreparedStatement psStockCheck = con.prepareStatement(sqlStock)) {
                                psStockCheck.setInt(1, serviceId);
                                try (ResultSet rsStock = psStockCheck.executeQuery()) {
                                    if (rsStock.next()) {
                                        int stock = rsStock.getInt("stock");
                                        if (stock < qty) {
                                            System.out.println("Not enough stock for service ID: " + serviceId);
                                            con.rollback(); // rollback toàn bộ
                                            return;
                                        }
                                    } else {
                                        System.out.println("Service not found: " + serviceId);
                                        con.rollback();
                                        return;
                                    }
                                }
                            }

                            // Trừ stock
                            final String sqlUpdateStock = "UPDATE services SET stock = stock - ? WHERE service_id=?";
                            try (PreparedStatement psStock = con.prepareStatement(sqlUpdateStock)) {
                                psStock.setInt(1, qty);
                                psStock.setInt(2, serviceId);
                                psStock.executeUpdate();
                            }
                        }
                    }
                }
            }

            // Cập nhật trạng thái order
            final String sqlUpdate = "UPDATE orders SET status=? WHERE order_id=?";
            try (PreparedStatement ps = con.prepareStatement(sqlUpdate)) {
                ps.setString(1, newStatus);
                ps.setInt(2, orderId);
                ps.executeUpdate();
            }

            con.commit(); // commit transaction

            System.out.println("Order status updated to: " + newStatus);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<RevenueReport> getRevenueByDate() {
        List<RevenueReport> list = new ArrayList<>();
        final String sql = """
                SELECT DATE(created_at) as day, 
                       SUM(total_amount) as revenue
                FROM orders
                WHERE status = 'PAID'
                GROUP BY DATE(created_at)
                ORDER BY DATE(created_at);
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String date = rs.getString("day");
                double revenue = rs.getDouble("revenue");
                list.add(new RevenueReport(date, revenue));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<TopItemReport> getTopSellingItems() {
        List<TopItemReport> list = new ArrayList<>();
        final String sql = """
            SELECT s.service_id, s.name, SUM(oi.quantity) AS total_sold
            FROM order_items oi
            JOIN orders o ON oi.order_id = o.order_id
            JOIN services s ON oi.service_id = s.service_id
            WHERE o.status = 'PAID'
            GROUP BY s.service_id, s.name
            ORDER BY total_sold DESC;
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("service_id");
                String name = rs.getString("name");
                int qty = rs.getInt("total_sold");
                list.add(new TopItemReport(id, name, qty));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}