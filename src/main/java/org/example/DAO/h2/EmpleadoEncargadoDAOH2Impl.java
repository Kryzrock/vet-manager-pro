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
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement();
            String createTableQuery = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME +
                    "(nombre STRING , cargo STRING, dni INT PRIMARY KEY, persona STRING)";
            statement.executeUpdate(createTableQuery);
            statement.close();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public EmpleadoEncargado guardarEmpleadoEncargado(EmpleadoEncargado empleadoEncargado) {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "INSERT INTO " + TABLE_NAME + "(nombre, dni) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, empleadoEncargado.getNombre());
            preparedStatement.setInt(3, empleadoEncargado.getDni());
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return empleadoEncargado;
    }

    @Override
    public List<EmpleadoEncargado> obtenerTodosLosEmpleados() {
        List<EmpleadoEncargado> empleadoEncargados = new ArrayList<>();

        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM " + TABLE_NAME;
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                String nombre = resultSet.getString("nombre");
                int dni = resultSet.getInt("dni");
                EmpleadoEncargado empleadoEncargado = new EmpleadoEncargado(nombre, dni);
                empleadoEncargados.add(empleadoEncargado);
            }
            resultSet.close();
            statement.close();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return empleadoEncargados;
    }

    @Override
    public EmpleadoEncargado buscarEmpleadoEncargadoPorNombre(String nombreEmpleadoEncargado) {
        String  sql = "SELECT * FROM " + TABLE_NAME + " WHERE nombre = ?";
        EmpleadoEncargado empleadoEncargado = null;

        try{
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nombreEmpleadoEncargado);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){

                String nombre = resultSet.getString("nombre");
                int documento = resultSet.getInt("dni");
                empleadoEncargado = new EmpleadoEncargado(nombre, documento);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return empleadoEncargado;
    }

    @Override
    public EmpleadoEncargado obtenerEmpleadoEncargadoPorDNI( int dni) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE dni = ?";
        EmpleadoEncargado empleadoEncargado = null;
        try{
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, dni);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                String nombre = resultSet.getString("nombre");
                int documento = resultSet.getInt("dni");
                empleadoEncargado = new EmpleadoEncargado(nombre, documento);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return empleadoEncargado;
    }

    @Override
    public void actualizarEmpleadoEncargado(EmpleadoEncargado empleadoEncargado, int dni) {
        String sql = "UPDATE" + TABLE_NAME + "SET nombre = ?, cargo = ?, dni = ? WHERE dni = ?";
        try{
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, empleadoEncargado.getNombre());
            preparedStatement.setInt(3, empleadoEncargado.getDni());
            preparedStatement.setInt(4, dni);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar Empleado" + e);
        }

    }

    @Override
    public void borrarEmpleadoEncargado(int dni) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE dni = ?";
        try {
            Connection connection = DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, dni);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error al borrar Empleado"+ e);
        }
    }

}
