package org.example.DAO.h2;

import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.models.EmpleadoEncargado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoEncargadoDAOH2Impl implements EmpleadoEncargadoDAO {
    private static final String TABLE_NAME = "EmpleadosEncargado";

    public EmpleadoEncargadoDAOH2Impl() {
    }

    @Override
    public EmpleadoEncargado guardarEmpleadoEncargado(EmpleadoEncargado empleadoEncargado) {
        String sql = "INSERT INTO " + TABLE_NAME + "(nombre, dni, username, password) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, empleadoEncargado.getNombre());
            preparedStatement.setInt(2, empleadoEncargado.getDni());
            preparedStatement.setString(3, empleadoEncargado.getUsername());
            preparedStatement.setString(4, empleadoEncargado.getPassword());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en EmpleadoDAO", e);
        }
        return empleadoEncargado;
    }

    @Override
    public List<EmpleadoEncargado> obtenerTodosLosEmpleados() {
        List<EmpleadoEncargado> empleadoEncargados = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                String nombre = resultSet.getString("nombre");
                int dni = resultSet.getInt("dni");
                String username = resultSet.getString("username");
                String pass = resultSet.getString("password");
                EmpleadoEncargado empleadoEncargado = new EmpleadoEncargado(nombre, username, dni, pass);
                empleadoEncargados.add(empleadoEncargado);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en EmpleadoDAO", e);
        }
        return empleadoEncargados;
    }

    @Override
    public EmpleadoEncargado buscarEmpleadoEncargadoPorNombre(String usernameSearch) {
        String  sql = "SELECT * FROM " + TABLE_NAME + " WHERE username = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, usernameSearch);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()){
                    String nombre = resultSet.getString("nombre");
                    int documento = resultSet.getInt("dni");
                    String user = resultSet.getString("username");
                    String pass = resultSet.getString("password");
                    return new EmpleadoEncargado(nombre, user, documento, pass);
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public EmpleadoEncargado obtenerEmpleadoEncargadoPorDNI( int dni) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE dni = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, dni);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()){
                    String nombre = resultSet.getString("nombre");
                    int documento = resultSet.getInt("dni");
                    String user = resultSet.getString("username");
                    String pass = resultSet.getString("password");
                    return new EmpleadoEncargado(nombre, user, documento, pass);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en EmpleadoDAO", e);
        }
        return null;
    }

    @Override
    public void actualizarEmpleadoEncargado(EmpleadoEncargado empleadoEncargado, int dni) {
        String sql = "UPDATE " + TABLE_NAME + " SET nombre = ?, username = ?, password = ? WHERE dni = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, empleadoEncargado.getNombre());
            preparedStatement.setString(2, empleadoEncargado.getUsername());
            preparedStatement.setString(3, empleadoEncargado.getPassword());
            preparedStatement.setInt(4, dni);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar Empleado", e);
        }

    }

    @Override
    public void borrarEmpleadoEncargado(int dni) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE dni = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, dni);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al borrar Empleado", e);
        }
    }

    @Override
    public EmpleadoEncargado autenticar(String username, String password) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE username = ? AND password = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String nombre = resultSet.getString("nombre");
                    int dni = resultSet.getInt("dni");
                    String user = resultSet.getString("username");
                    String pass = resultSet.getString("password");
                    return new EmpleadoEncargado(nombre, user, dni, pass);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en EmpleadoDAO", e);
        }
        return null;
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
            throw new RuntimeException("Error al contar empleados encargados", e);
        }
        return 0;
    }
}
