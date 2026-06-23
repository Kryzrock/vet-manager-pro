package org.example.DAO.h2;
import org.example.DAO.interfaces.MascotaDAO;
import org.example.models.Mascotas.Gato;
import org.example.models.Mascotas.Mascota;
import org.example.models.Mascotas.Perro;
import org.example.models.Mascotas.Ave;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class MascotaDAOH2impl implements MascotaDAO {

    private static final String TABLE_NAME = "Mascota";

    public MascotaDAOH2impl() {
    }

    @Override
    public Mascota guardarMascota(Mascota mascota) {
        String insertQuery = "INSERT INTO " + TABLE_NAME + " (name, raza, fechaNacimiento, peso, tipoMascota) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getRaza());
            ps.setDate(3, new java.sql.Date(mascota.getFechaNacimiento().getTime()));
            ps.setDouble(4, mascota.getPeso());
            ps.setString(5, mascota.getEspecie());
            
            ps.executeUpdate();
            
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    mascota.setId(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar mascota en el DAO", e);
        }
        return mascota;
    }

    @Override
    public List<Mascota> obtenerMascotas() {
        List<Mascota> mascotas = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NAME;

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(selectQuery)) {
            while (rs.next()) {
                mascotas.add(mapResultSetToMascota(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener todas las mascotas en el DAO", e);
        }
        return mascotas;
    }

    @Override
    public void actualizarMascota(Mascota mascota, int id) {
        String sql = "UPDATE " + TABLE_NAME + " SET name = ?, raza = ?, fechaNacimiento = ?, peso = ?, tipoMascota = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getRaza());
            ps.setDate(3, new java.sql.Date(mascota.getFechaNacimiento().getTime()));
            ps.setDouble(4, mascota.getPeso());
            ps.setString(5, mascota.getEspecie());
            ps.setInt(6, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar mascota en el DAO", e);
        }
    }

    @Override
    public Mascota obtenerMascotaPorDNI(int id) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToMascota(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener mascota por ID en el DAO", e);
        }
        return null;
    }

    @Override
    public void borrarMascota(int id) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al borrar mascota en el DAO", e);
        }
    }

    /**
     * Factory Method interno para instanciación polimórfica.
     * Mapea una fila del ResultSet a la subclase correcta de Mascota.
     */
    private Mascota mapResultSetToMascota(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nombre = rs.getString("name");
        String raza = rs.getString("raza");
        Date fechaNacimiento = rs.getDate("fechaNacimiento");
        double peso = rs.getDouble("peso");
        String tipoMascota = rs.getString("tipoMascota");

        if ("Gato".equalsIgnoreCase(tipoMascota)) {
            return new Gato(id, nombre, raza, fechaNacimiento, peso);
        } else if ("Perro".equalsIgnoreCase(tipoMascota)) {
            return new Perro(id, nombre, raza, fechaNacimiento, peso);
        } else if ("Ave".equalsIgnoreCase(tipoMascota)) {
            return new Ave(id, nombre, raza, fechaNacimiento, peso);
        } else {
            throw new IllegalArgumentException("Tipo de mascota desconocido: " + tipoMascota);
        }
    }

    @Override
    public int count() {
        String query = "SELECT COUNT(*) FROM " + TABLE_NAME;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al contar mascotas", e);
        }
        return 0;
    }
}
