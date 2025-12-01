package org.example.DAO.h2;

import org.example.DAO.interfaces.AdopcionDAO;
import org.example.DAO.interfaces.AdoptanteDAO;
import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.DAO.interfaces.MascotaDAO;
import org.example.models.Adopcion;
import org.example.models.Adoptante;
import org.example.models.EmpleadoEncargado;
import org.example.models.Mascotas.Mascota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdopcionDAOH2Impl implements AdopcionDAO {

    private AdoptanteDAO adoptanteDAO;
    private MascotaDAO mascotaDAO;
    private EmpleadoEncargadoDAO empleadoEncargadoDAO;

    private static final String URL = "jdbc:h2:./data/test";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static final String TABLE_NAME = "EmpleadosEncargado";

    public AdopcionDAOH2Impl(AdopcionDAO adopcionDAO, EmpleadoEncargadoDAO empleadoEncargadoDAO, MascotaDAO mascotaDAO) {
        this.adoptanteDAO = adoptanteDAO;
        this.mascotaDAO = mascotaDAO;
        this.empleadoEncargadoDAO = empleadoEncargadoDAO;

    }

    @Override
    public boolean guardarAdopcion(Adopcion adopcion) {

        String sql ="INSERT INTO adopcion (adoptante_id, mascota_id, empleado_id) VALUES (?, ?, ?";

        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, adopcion.getAdoptante().getDni());
            preparedStatement.setInt(2, adopcion.getMascota().getId());
            preparedStatement.setInt(3, adopcion.getEmpleadoEncargado().getDni());

            return preparedStatement.executeUpdate() > 0;

        }catch (Exception e){
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Adopcion> obtenerAdopciones() {
        List<Adopcion> adopciones = new ArrayList<>();
        Adopcion adopcion = null;
        Adoptante adoptante = null;
        Mascota mascota = null;
        EmpleadoEncargado empleado = null;

            try{
                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement statement = connection.createStatement();
                String sql ="SELECT * FROM adopcion";
                ResultSet resultSet = statement.executeQuery(sql);
                while(resultSet.next()){
                    mascota = this.mascotaDAO.obtenerMascotaPorDNI(resultSet.getInt("mascota_id"));
                    empleado = this.empleadoEncargadoDAO.obtenerEmpleadoEncargadoPorDNI(resultSet.getInt("empleado_dni"));
                    adoptante = this.adoptanteDAO.obtenerAdoptantePorDNI(resultSet.getInt("adoptante_id"));
                    adopcion = new Adopcion(mascota, empleado, adoptante);
                    adopciones.add(adopcion);
                }
                resultSet.close();
                statement.close();
                connection.close();

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        return adopciones;
    }

    @Override
    public Adopcion obtenerAdopcionPorId(int id) {

        String sql = "SELECT * FROM" + TABLE_NAME + " WHERE adoptanteId = ?";
        Adopcion adopcion = null;
        Adoptante adoptante = null;
        Mascota mascota = null;
        EmpleadoEncargado empleado = null;
                try{
                    Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                    PreparedStatement preparedStatement = connection.prepareStatement(sql);
                    preparedStatement.setInt(1, id);
                    ResultSet resultSet = preparedStatement.executeQuery();
                    if(resultSet.next()){

                        mascota = this.mascotaDAO.obtenerMascotaPorDNI(resultSet.getInt("mascota_id"));
                        empleado = this.empleadoEncargadoDAO.obtenerEmpleadoEncargadoPorDNI(resultSet.getInt("empleado_dni"));
                        adoptante = this.adoptanteDAO.obtenerAdoptantePorDNI(resultSet.getInt("adoptante_id"));
                        adopcion = new Adopcion(mascota, empleado, adoptante);
            }

        } catch (SQLException e){
            e.printStackTrace();
        }
        return adopcion;
    }
}
