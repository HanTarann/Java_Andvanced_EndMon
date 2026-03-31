package dao;

import entity.Service;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderItemDAO {

    public Service getServiceById(int id) {
        Service service = null;
        String sql = "SELECT service_id, name, price FROM services WHERE service_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                service = new Service(
                        rs.getInt("service_id"),
                        rs.getString("name"),
                        "",
                        rs.getDouble("price"),
                        0
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return service;
    }

    public void addOrderItem(int orderId, int serviceId, int quantity, double price) {

        String sql = "INSERT INTO order_items(order_id, service_id, quantity, price) VALUES (?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setInt(2, serviceId);
            ps.setInt(3, quantity);
            ps.setDouble(4, price);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}