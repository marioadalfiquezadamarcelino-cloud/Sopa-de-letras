package mvc.modelo;

import java.sql.*;
import java.util.*;

public class AlumnoDAO {
    private Connection conectar() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/mvc_demo", "root", "");
    }

    public void insertar(Alumno a) {
        try (Connection conn = conectar()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO alumnos(nombre, email) VALUES (?, ?)");
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getEmail());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Alumno> listar() {
        List<Alumno> lista = new ArrayList<>();
        try (Connection conn = conectar()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM alumnos");
            while (rs.next()) {
                lista.add(new Alumno(rs.getInt("id"), rs.getString("nombre"), rs.getString("email")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
