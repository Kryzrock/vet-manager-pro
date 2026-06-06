package org.example.DAO.h2;

import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.models.EmpleadoEncargado;
import org.example.models.Persona;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoEncargadoDAOH2Impl implements EmpleadoEncargadoDAO {
    private static final String URL = "jdbc:h2:./data/test";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static final String TABLE_NAME = "EmpleadosEncargado";

    public EmpleadoEncargadoDAOH2Impl() {
    }

    @Override
    public EmpleadoEncargado guardarEmpleadoEncargado(EmpleadoEncargado empleadoEncargado) {
        String sql = "INSERT INTO " + TABLE_NAME + "(nombre, dni) VALUES (?, ?)";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, empleadoEncargado.getNombre());
            preparedStatement.setInt(2, empleadoEncargado.getDni());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return empleadoEncargado;
    }

    @Override
    public List<EmpleadoEncargado> obtenerTodosLosEmpleados() {
        List<EmpleadoEncargado> empleadoEncargados = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                String nombre = resultSet.getString("nombre");
                int dni = resultSet.getInt("dni");
                EmpleadoEncargado empleadoEncargado = new EmpleadoEncargado(nombre, dni);
                empleadoEncargados.add(empleadoEncargado);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return empleadoEncargados;
    }

    @Override
    public EmpleadoEncargado buscarEmpleadoEncargadoPorNombre(String nombreEmpleadoEncargado) {
        String  sql = "SELECT * FROM " + TABLE_NAME + " WHERE nombre = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, nombreEmpleadoEncargado);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()){
                    String nombre = resultSet.getString("nombre");
                    int documento = resultSet.getInt("dni");
                    return new EmpleadoEncargado(nombre, documento);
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
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, dni);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()){
                    String nombre = resultSet.getString("nombre");
                    int documento = resultSet.getInt("dni");
                    return new EmpleadoEncargado(nombre, documento);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizarEmpleadoEncargado(EmpleadoEncargado empleadoEncargado, int dni) {
        String sql = "UPDATE " + TABLE_NAME + " SET nombre = ?, dni = ? WHERE dni = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, empleadoEncargado.getNombre());
            preparedStatement.setInt(2, empleadoEncargado.getDni());
            preparedStatement.setInt(3, dni);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar Empleado", e);
        }

    }

    @Override
    public void borrarEmpleadoEncargado(int dni) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE dni = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, dni);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al borrar Empleado", e);
        }
    }

}
