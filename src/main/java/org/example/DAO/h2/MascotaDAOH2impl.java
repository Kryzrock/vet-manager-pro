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


    public void MascotaDAOH2Impl() {
        try{
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement();
            String createTableQuery = "CREATE TABLE IF NOT EXIST" + TABLE_NAME + "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name VARCHAR(50) NOT NULL, fechaNacimiento DATE, peso DOUBLE NOT NULL)";
            statement.executeUpdate(createTableQuery);
            statement.close();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public Mascota guardarMascota(Mascota mascota) {
        try{
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            String insertQuery = "INSERT INTO " + TABLE_NAME + " (name, fechaNacimiento, peso) VALUES (?, ? ,?)";
            PreparedStatement ps = connection.prepareStatement(insertQuery);

            ps.setString(1, mascota.getNombre());
            ps.setDate(2, (Date) mascota.getFechaNacimiento());
            ps.setDouble(3, mascota.getPeso());
            ps.executeUpdate();
            ps.close();
            connection.close();

        } catch (SQLException e){
            e.printStackTrace();
        }
        return mascota;

    }

    @Override
    public List<Mascota> obtenerMascotas() {
        List<Mascota> mascotas = new ArrayList<>();

        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement st = connection.createStatement();
            String selectQuery = "SELECT * FROM " + TABLE_NAME;
            ResultSet rs = st.executeQuery(selectQuery);
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                Date fechaNacimiento = rs.getDate("fechaNacimiento");
                double peso = rs.getDouble("peso");
                String tipoMascota = rs.getString("tipoMascota");

               if(tipoMascota.equals("Gato")){
                   mascotas.add(new Gato(nombre, fechaNacimiento, peso));
               } else if (tipoMascota.equals("Perro")) {
                   mascotas.add(new Perro(nombre, fechaNacimiento, peso));
               }
               rs.close();
               st.close();
               connection.close();
            }

        } catch (SQLException e){
            e.printStackTrace();
        }
        return mascotas;
    }

    @Override
    public void actualizarMascota(Mascota mascota, int id) {
        String sql = "UPDATE " + TABLE_NAME + " SET name = ?, peso = ? WHERE id = ?";
        try{
            Connection connection = DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, mascota.getNombre());
            preparedStatement.setDouble(2, mascota.getPeso());
            preparedStatement.setInt(3, id);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public Mascota obtenerMascotaPorDNI(int id) {
       /* String sql = "SELECT * FROM " + TABLE_NAME + " WHERE id = ?";
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                String nombre = rs.getString("nombre");
                String fechaNacimiento = rs.getDate("fechaNacimiento");
                int peso = rs.getInt("peso");
            }
            rs.close();
            ps.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }*/
        return null;
    }
    @Override
    public void borrarMascota(int id) {

    }


}
