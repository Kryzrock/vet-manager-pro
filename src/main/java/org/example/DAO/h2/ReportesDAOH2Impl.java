package org.example.DAO.h2;

import org.example.DAO.interfaces.ReportesDAO;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportesDAOH2Impl implements ReportesDAO {

    @Override
    public List<Map<String, Object>> obtenerTop3MascotasAdoptadas() {
        String sql = "SELECT m.name AS Mascota, COUNT(a.id) AS Total " +
                     "FROM Mascota m " +
                     "JOIN adopcion a ON m.id = a.mascota_id " +
                     "GROUP BY m.id, m.name " +
                     "ORDER BY Total DESC " +
                     "LIMIT 3";
        return ejecutarConsulta(sql);
    }

    @Override
    public List<Map<String, Object>> obtenerTopEmpleadosAdopciones() {
        String sql = "SELECT e.nombre AS Empleado, COUNT(a.id) AS Total " +
                     "FROM EmpleadosEncargado e " +
                     "JOIN adopcion a ON e.dni = a.empleado_id " +
                     "GROUP BY e.dni, e.nombre " +
                     "ORDER BY Total DESC";
        return ejecutarConsulta(sql);
    }

    @Override
    public List<Map<String, Object>> obtenerAdopcionesPorEspecie() {
        String sql = "SELECT m.tipoMascota AS Especie, COUNT(a.id) AS Total " +
                     "FROM Mascota m " +
                     "JOIN adopcion a ON m.id = a.mascota_id " +
                     "GROUP BY m.tipoMascota";
        return ejecutarConsulta(sql);
    }

    @Override
    public List<Map<String, Object>> obtenerAdopcionesPorRangoFecha(LocalDate inicio, LocalDate fin) {
        String sql = "SELECT a.id, m.name AS Mascota, m.tipoMascota AS Especie, ad.name AS Adoptante, e.nombre AS Empleado, a.fecha " +
                     "FROM adopcion a " +
                     "JOIN Mascota m ON a.mascota_id = m.id " +
                     "JOIN adoptante ad ON a.adoptante_id = ad.dni " +
                     "JOIN EmpleadosEncargado e ON a.empleado_id = e.dni " +
                     "WHERE a.fecha BETWEEN ? AND ?";
        
        List<Map<String, Object>> resultados = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(inicio));
            ps.setDate(2, Date.valueOf(fin));
            try (ResultSet rs = ps.executeQuery()) {
                resultados = resultSetToList(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultados;
    }

    private List<Map<String, Object>> ejecutarConsulta(String sql) {
        List<Map<String, Object>> resultados = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            resultados = resultSetToList(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultados;
    }

    private List<Map<String, Object>> resultSetToList(ResultSet rs) throws SQLException {
        List<Map<String, Object>> list = new ArrayList<>();
        ResultSetMetaData md = rs.getMetaData();
        int columns = md.getColumnCount();
        while (rs.next()) {
            Map<String, Object> row = new HashMap<>(columns);
            for (int i = 1; i <= columns; ++i) {
                row.put(md.getColumnLabel(i), rs.getObject(i));
            }
            list.add(row);
        }
        return list;
    }
}
