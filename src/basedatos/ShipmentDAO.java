package basedatos;

import basedatos.DBConnection;
import java.sql.*;
import java.util.*;

public class ShipmentDAO {

    public void insert(Shipment s) {
        String sql = "INSERT INTO shipments VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, s.getId());
            stmt.setInt(2, s.getOrderId());
            stmt.setDate(3, s.getDate());
            stmt.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Shipment> getAll() {
        List<Shipment> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM shipments")) {

            while (rs.next()) {
                list.add(new Shipment(
                        rs.getInt("shipment_id"),
                        rs.getInt("order_id"),
                        rs.getDate("shipment_date")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }
}