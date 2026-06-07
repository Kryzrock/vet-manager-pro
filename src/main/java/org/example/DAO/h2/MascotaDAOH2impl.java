package org.example.DAO.h2;
import org.example.DAO.interfaces.MascotaDAO;
import org.example.models.Mascotas.Gato;
import org.example.models.Mascotas.Mascota;
import org.example.models.Mascotas.Perro;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class MascotaDAOH2impl implements MascotaDAO {

    private static final String URL = "jdbc:h2:./data/test";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static final String TABLE_NAME = "Mascota";


    public MascotaDAOH2impl() {
    }


    @Override
    public Mascota guardarMascota(Mascota mascota) {
        String insertQuery = "INSERT INTO " + TABLE_NAME + " (name, fechaNacimiento, peso, tipoMascota) VALUES (?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = connection.prepareStatement(insertQuery)) {

            ps.setString(1, mascota.getNombre());
            ps.setDate(2, new java.sql.Date(mascota.getFechaNacimiento().getTime()));
            ps.setDouble(3, mascota.getPeso());
            ps.setString(4, (mascota instanceof Gato) ? "Gato" : "Perro");
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en MascotaDAO", e);
        }
        return mascota;

    }

    @Override
    public List<Mascota> obtenerMascotas() {
        List<Mascota> mascotas = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NAME;

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(selectQuery)) {
            while (rs.next()) {
                String nombre = rs.getString("name");
                Date fechaNacimiento = rs.getDate("fechaNacimiento");
                double peso = rs.getDouble("peso");
                String tipoMascota = rs.getString("tipoMascota");

               if("Gato".equals(tipoMascota)){
                   mascotas.add(new Gato(nombre, fechaNacimiento, peso));
               } else if ("Perro".equals(tipoMascota)) {
                   mascotas.add(new Perro(nombre, fechaNacimiento, peso));
               }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en MascotaDAO", e);
        }
        return mascotas;
    }

    @Override
    public void actualizarMascota(Mascota mascota, int id) {
        String sql = "UPDATE " + TABLE_NAME + " SET name = ?, peso = ? WHERE id = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, mascota.getNombre());
            preparedStatement.setDouble(2, mascota.getPeso());
            preparedStatement.setInt(3, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en MascotaDAO", e);
        }
    }

    @Override
    public Mascota obtenerMascotaPorDNI(int id) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE id = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String nombre = rs.getString("name");
                    Date fechaNacimiento = rs.getDate("fechaNacimiento");
                    double peso = rs.getDouble("peso");
                    String tipoMascota = rs.getString("tipoMascota");

                    if ("Gato".equals(tipoMascota)) {
                        return new Gato(nombre, fechaNacimiento, peso);
                    } else if ("Perro".equals(tipoMascota)) {
                        return new Perro(nombre, fechaNacimiento, peso);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en MascotaDAO", e);
        }
        return null;
    }

    @Override
    public void borrarMascota(int id) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE id = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en MascotaDAO", e);
        }
    }


}
