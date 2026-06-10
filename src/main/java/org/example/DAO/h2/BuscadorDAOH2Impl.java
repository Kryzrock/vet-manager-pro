package org.example.DAO.h2;

import org.example.DAO.interfaces.BuscadorDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BuscadorDAOH2Impl implements BuscadorDAO {

    @Override
    public List<Map<String, Object>> buscarGlobal(String termino) {
        String queryTermino = "%" + termino.toLowerCase() + "%";
        
        String sql = 
            "SELECT 'Mascota' AS tipo_entidad, name AS nombre_entidad, fecha_creacion AS fecha_registro, modificado_por " +
            "FROM Mascota " +
            "WHERE LOWER(name) LIKE ? " +
            "UNION " +
            "SELECT 'Adoptante' AS tipo_entidad, name AS nombre_entidad, fecha_creacion AS fecha_registro, modificado_por " +
            "FROM adoptante " +
            "WHERE LOWER(name) LIKE ? " +
            "UNION " +
            "SELECT 'Empleado' AS tipo_entidad, nombre AS nombre_entidad, fecha_creacion AS fecha_registro, modificado_por " +
            "FROM EmpleadosEncargado " +
            "WHERE LOWER(nombre) LIKE ? " +
            "ORDER BY fecha_registro DESC";

        List<Map<String, Object>> resultados = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, queryTermino);
            ps.setString(2, queryTermino);
            ps.setString(3, queryTermino);

            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                int columns = md.getColumnCount();
                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>(columns);
                    for (int i = 1; i <= columns; i++) {
                        row.put(md.getColumnLabel(i).toLowerCase(), rs.getObject(i));
                    }
                    resultados.add(row);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error en la búsqueda global", e);
        }
        return resultados;
    }
}
