package basedatos;

import basedatos.DBConnection;

import java.sql.*;
import java.util.*;

public class CustomerDAO {

    public void insert(Customer c) {
        String sql = "INSERT INTO customers VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, c.getId());
            stmt.setString(2, c.getName());
            stmt.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Customer> getAll() {
        List<Customer> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM customers")) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("customer_name")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }
    
    // UPDATE
public void update(Customer c) {

    String sql = "UPDATE customers SET customer_name=? WHERE customer_id=?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, c.getName());
        stmt.setInt(2, c.getId());

        stmt.executeUpdate();

        System.out.println("Cliente actualizado");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public void delete(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM customers WHERE customer_id=?")) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }
}