package basedatos;

import basedatos.DBConnection;
import java.sql.*;
import java.util.*;

public class OrderDAO {

    public void insert(Order o) {
        String sql = "INSERT INTO orders VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, o.getId());
            stmt.setInt(2, o.getCustomerId());
            stmt.setDate(3, o.getDate());
            stmt.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Order> getAll() {
        List<Order> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM orders")) {

            while (rs.next()) {
                list.add(new Order(
                        rs.getInt("order_id"),
                        rs.getInt("customer_id"),
                        rs.getDate("order_date")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }

    public void delete(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM orders WHERE order_id=?")) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }
}