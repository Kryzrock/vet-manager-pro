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

    public AdopcionDAOH2Impl(AdoptanteDAO adoptanteDAO, EmpleadoEncargadoDAO empleadoEncargadoDAO, MascotaDAO mascotaDAO) {
        this.adoptanteDAO = adoptanteDAO;
        this.mascotaDAO = mascotaDAO;
        this.empleadoEncargadoDAO = empleadoEncargadoDAO;
    }

    @Override
    public boolean guardarAdopcion(Adopcion adopcion) {
        String sql ="INSERT INTO adopcion (adoptante_id, mascota_id, empleado_id) VALUES (?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, adopcion.getAdoptante().getDni());
            preparedStatement.setInt(2, adopcion.getMascota().getId());
            preparedStatement.setInt(3, adopcion.getEmpleadoEncargado().getDni());

            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en AdopcionDAO", e);
        }

        return false;
    }

    @Override
    public List<Adopcion> obtenerAdopciones() {
        List<Adopcion> adopciones = new ArrayList<>();
        String sql ="SELECT * FROM adopcion";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while(resultSet.next()){
                Mascota mascota = this.mascotaDAO.obtenerMascotaPorDNI(resultSet.getInt("mascota_id"));
                EmpleadoEncargado empleado = this.empleadoEncargadoDAO.obtenerEmpleadoEncargadoPorDNI(resultSet.getInt("empleado_id"));
                Adoptante adoptante = this.adoptanteDAO.obtenerAdoptantePorDNI(resultSet.getInt("adoptante_id"));
                if (mascota != null && empleado != null && adoptante != null) {
                    adopciones.add(new Adopcion(mascota, empleado, adoptante));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en AdopcionDAO", e);
        }
        return adopciones;
    }

    @Override
    public Adopcion obtenerAdopcionPorId(int id) {
        String sql = "SELECT * FROM adopcion WHERE id = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()){
                    Mascota mascota = this.mascotaDAO.obtenerMascotaPorDNI(resultSet.getInt("mascota_id"));
                    EmpleadoEncargado empleado = this.empleadoEncargadoDAO.obtenerEmpleadoEncargadoPorDNI(resultSet.getInt("empleado_id"));
                    Adoptante adoptante = this.adoptanteDAO.obtenerAdoptantePorDNI(resultSet.getInt("adoptante_id"));
                    return new Adopcion(mascota, empleado, adoptante);
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean estaMascotaAdoptada(int mascotaId) {
        String sql = "SELECT COUNT(*) FROM adopcion WHERE mascota_id = ?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, mascotaId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en AdopcionDAO", e);
        }
        return false;
    }
}
