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

    public AdopcionDAOH2Impl(AdoptanteDAO adoptanteDAO, EmpleadoEncargadoDAO empleadoEncargadoDAO, MascotaDAO mascotaDAO) {
        this.adoptanteDAO = adoptanteDAO;
        this.mascotaDAO = mascotaDAO;
        this.empleadoEncargadoDAO = empleadoEncargadoDAO;
    }

    @Override
    public boolean guardarAdopcion(Adopcion adopcion) {
        String sql ="INSERT INTO adopcion (adoptante_id, mascota_id, empleado_id) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, adopcion.getAdoptante().getDni());
            preparedStatement.setInt(2, adopcion.getMascota().getId());
            preparedStatement.setInt(3, adopcion.getEmpleadoEncargado().getDni());

            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en AdopcionDAO", e);
        }
    }

    private static class RawAdopcionData {
        int id;
        int adoptanteId;
        int mascotaId;
        int empleadoId;
        Date fecha;
    }

    @Override
    public List<Adopcion> obtenerAdopciones() {
        List<Adopcion> adopciones = new ArrayList<>();
        String sql ="SELECT * FROM adopcion";
        List<RawAdopcionData> rawList = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while(resultSet.next()){
                RawAdopcionData raw = new RawAdopcionData();
                raw.id = resultSet.getInt("id");
                raw.adoptanteId = resultSet.getInt("adoptante_id");
                raw.mascotaId = resultSet.getInt("mascota_id");
                raw.empleadoId = resultSet.getInt("empleado_id");
                raw.fecha = resultSet.getDate("fecha");
                rawList.add(raw);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al acceder a la base de datos en AdopcionDAO", e);
        }

        for (RawAdopcionData raw : rawList) {
            Mascota mascota = this.mascotaDAO.obtenerMascotaPorDNI(raw.mascotaId);
            EmpleadoEncargado empleado = this.empleadoEncargadoDAO.obtenerEmpleadoEncargadoPorDNI(raw.empleadoId);
            Adoptante adoptante = this.adoptanteDAO.obtenerAdoptantePorDNI(raw.adoptanteId);
            if (mascota != null && empleado != null && adoptante != null) {
                Adopcion adopcion = new Adopcion(mascota, empleado, adoptante);
                adopcion.setId(raw.id);
                if (raw.fecha != null) {
                    adopcion.setFechaAdopcion(raw.fecha.toLocalDate());
                }
                adopciones.add(adopcion);
            }
        }
        return adopciones;
    }

    @Override
    public Adopcion obtenerAdopcionPorId(int id) {
        String sql = "SELECT * FROM adopcion WHERE id = ?";
        RawAdopcionData raw = null;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()){
                    raw = new RawAdopcionData();
                    raw.id = resultSet.getInt("id");
                    raw.adoptanteId = resultSet.getInt("adoptante_id");
                    raw.mascotaId = resultSet.getInt("mascota_id");
                    raw.empleadoId = resultSet.getInt("empleado_id");
                    raw.fecha = resultSet.getDate("fecha");
                }
            }
        } catch (SQLException e){
            throw new RuntimeException("Error al obtener adopción por ID", e);
        }

        if (raw != null) {
            Mascota mascota = this.mascotaDAO.obtenerMascotaPorDNI(raw.mascotaId);
            EmpleadoEncargado empleado = this.empleadoEncargadoDAO.obtenerEmpleadoEncargadoPorDNI(raw.empleadoId);
            Adoptante adoptante = this.adoptanteDAO.obtenerAdoptantePorDNI(raw.adoptanteId);
            if (mascota != null && empleado != null && adoptante != null) {
                Adopcion adopcion = new Adopcion(mascota, empleado, adoptante);
                adopcion.setId(raw.id);
                if (raw.fecha != null) {
                    adopcion.setFechaAdopcion(raw.fecha.toLocalDate());
                }
                return adopcion;
            }
        }
        return null;
    }

    @Override
    public boolean estaMascotaAdoptada(int mascotaId) {
        String sql = "SELECT COUNT(*) FROM adopcion WHERE mascota_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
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

    @Override
    public List<Adopcion> buscarPorMascotaId(int mascotaId) {
        List<Adopcion> list = new ArrayList<>();
        String sql = "SELECT * FROM adopcion WHERE mascota_id = ?";
        List<RawAdopcionData> rawList = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, mascotaId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    RawAdopcionData raw = new RawAdopcionData();
                    raw.id = resultSet.getInt("id");
                    raw.adoptanteId = resultSet.getInt("adoptante_id");
                    raw.mascotaId = resultSet.getInt("mascota_id");
                    raw.empleadoId = resultSet.getInt("empleado_id");
                    raw.fecha = resultSet.getDate("fecha");
                    rawList.add(raw);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar adopciones por mascota ID", e);
        }

        for (RawAdopcionData raw : rawList) {
            Mascota mascota = this.mascotaDAO.obtenerMascotaPorDNI(raw.mascotaId);
            EmpleadoEncargado empleado = this.empleadoEncargadoDAO.obtenerEmpleadoEncargadoPorDNI(raw.empleadoId);
            Adoptante adoptante = this.adoptanteDAO.obtenerAdoptantePorDNI(raw.adoptanteId);
            if (mascota != null && empleado != null && adoptante != null) {
                Adopcion adopcion = new Adopcion(mascota, empleado, adoptante);
                adopcion.setId(raw.id);
                if (raw.fecha != null) {
                    adopcion.setFechaAdopcion(raw.fecha.toLocalDate());
                }
                list.add(adopcion);
            }
        }
        return list;
    }

    @Override
    public int count() {
        String query = "SELECT COUNT(*) FROM adopcion";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al contar adopciones", e);
        }
        return 0;
    }
}
