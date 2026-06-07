package org.example.DAO.h2;

import org.example.DAO.interfaces.AdoptanteDAO;
import org.example.models.Adoptante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdoptanteDAOH2Impl implements AdoptanteDAO {

    private static final String URL = "jdbc:h2:./data/test";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static final String TABLE_NAME = "adoptante";

    public AdoptanteDAOH2Impl() {
    }


    @Override
    public Adoptante guardarAdoptante(Adoptante adoptante) {
        String sql = "INSERT INTO " + TABLE_NAME + " (name, age, direccion, dni) VALUES (?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, adoptante.getNombre());
            preparedStatement.setInt(2, adoptante.getEdad());
            preparedStatement.setString(3, adoptante.getDireccion());
            preparedStatement.setInt(4, adoptante.getDni());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en AdoptanteDAO", e);
        }
        return adoptante;
    }

    @Override
    public List<Adoptante> obtenerTodosAdoptantes() {
        List<Adoptante> adoptantes = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                String nombre = resultSet.getString("name");
                int edad = resultSet.getInt("age");
                String direccion = resultSet.getString("direccion");
                int dni = resultSet.getInt("dni");
                Adoptante adoptante = new Adoptante(nombre, edad, direccion, dni);
                adoptantes.add(adoptante);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en AdoptanteDAO", e);
        }
        return adoptantes;
    }

    @Override
    public Adoptante obtenerAdoptantePorDNI(int dni) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE dni = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, dni);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String nombre = resultSet.getString("name");
                    int edad = resultSet.getInt("age");
                    String direccion = resultSet.getString("direccion");
                    int documento = resultSet.getInt("dni");
                    return new Adoptante(nombre, edad, direccion, documento);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en AdoptanteDAO", e);
        }
        return null;
    }

    @Override
    public void actualizarAdoptante(Adoptante adoptante, int dni) {
        String sql = "UPDATE " + TABLE_NAME + " SET name=?, age=?, direccion=?, dni=? WHERE dni=?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, adoptante.getNombre());
            preparedStatement.setInt(2, adoptante.getEdad());
            preparedStatement.setString(3, adoptante.getDireccion());
            preparedStatement.setInt(4, adoptante.getDni());
            preparedStatement.setInt(5, dni);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar Adoptante", e);
        }
    }

    @Override
    public void borrarAdoptante(int dni) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE dni = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, dni);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al borrar Adoptante", e);
        }
    }
}
