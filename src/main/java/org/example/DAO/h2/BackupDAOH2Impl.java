package org.example.DAO.h2;

import org.example.DAO.interfaces.BackupDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BackupDAOH2Impl implements BackupDAO {

    @Override
    public void generarBackupSQL(String destPath) {
        String sql = "SCRIPT TO ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, destPath);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException("Error al generar el backup SQL", e);
        }
    }
}
