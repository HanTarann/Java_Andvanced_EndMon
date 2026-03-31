package dao;

import entity.PC;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PCDAO {

    // ================= ADMIN =================

    public List<PC> getAll() {

        List<PC> list = new ArrayList<>();
        final String sql = "SELECT * FROM pcs";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                PC pc = new PC(
                        rs.getInt("pc_id"),
                        rs.getString("pc_number"),
                        rs.getInt("zone_id"),
                        rs.getString("configuration"),
                        rs.getDouble("price_per_hour"),
                        rs.getString("status")
                );

                list.add(pc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= GET PC BY ID =================

    public PC getById(int id) {

        String sql = "SELECT * FROM pcs WHERE pc_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new PC(
                        rs.getInt("pc_id"),
                        rs.getString("pc_number"),
                        rs.getInt("zone_id"),
                        rs.getString("configuration"),
                        rs.getDouble("price_per_hour"),
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ================= EXISTS =================

    public boolean exists(int id) {

        String sql = "SELECT pc_id FROM pcs WHERE pc_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================= ADD PC =================

    public void add(PC pc) {

        String sql = """
                INSERT INTO pcs(pc_number,zone_id,configuration,price_per_hour,status)
                VALUES(?,?,?,?,?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pc.getPcNumber());
            ps.setInt(2, pc.getZoneId());
            ps.setString(3, pc.getConfiguration());
            ps.setDouble(4, pc.getPricePerHour());
            ps.setString(5, pc.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE PC =================

    public void update(PC pc) {

        String sql = """
                UPDATE pcs
                SET pc_number=?, zone_id=?, configuration=?, price_per_hour=?, status=?
                WHERE pc_id=?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pc.getPcNumber());
            ps.setInt(2, pc.getZoneId());
            ps.setString(3, pc.getConfiguration());
            ps.setDouble(4, pc.getPricePerHour());
            ps.setString(5, pc.getStatus());
            ps.setInt(6, pc.getPcId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= DELETE PC =================

    public void delete(int id) {

        String sql = "DELETE FROM pcs WHERE pc_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= CUSTOMER =================

    // PC AVAILABLE
    public List<PC> getAvailablePC() {

        List<PC> list = new ArrayList<>();

        String sql = "SELECT * FROM pcs WHERE status='AVAILABLE'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                PC pc = new PC(
                        rs.getInt("pc_id"),
                        rs.getString("pc_number"),
                        rs.getInt("zone_id"),
                        rs.getString("configuration"),
                        rs.getDouble("price_per_hour"),
                        rs.getString("status")
                );

                list.add(pc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= PC BY ZONE =================

    public List<PC> getByZone(int zoneId) {

        List<PC> list = new ArrayList<>();

        String sql = """
                SELECT * FROM pcs
                WHERE zone_id=? AND status='AVAILABLE'
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, zoneId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                PC pc = new PC(
                        rs.getInt("pc_id"),
                        rs.getString("pc_number"),
                        rs.getInt("zone_id"),
                        rs.getString("configuration"),
                        rs.getDouble("price_per_hour"),
                        rs.getString("status")
                );

                list.add(pc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= UPDATE STATUS =================

    public void updateStatus(int pcId, String status) {

        String sql = "UPDATE pcs SET status=? WHERE pc_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, pcId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}