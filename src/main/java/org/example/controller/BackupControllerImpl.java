package org.example.controller;

import org.example.DAO.interfaces.BackupDAO;
import org.example.ui.BackupView;
import javax.swing.*;

public class BackupControllerImpl {

    private final BackupDAO backupDAO;
    private final BackupView view;

    public BackupControllerImpl(BackupDAO backupDAO, BackupView view) {
        this.backupDAO = backupDAO;
        this.view = view;
        initListeners();
    }

    private void initListeners() {
        view.getBtnGenerarBackup().addActionListener(e -> ejecutarBackup());
    }

    private void ejecutarBackup() {
        try {
            backupDAO.generarBackupSQL();
            JOptionPane.showMessageDialog(view, 
                "El archivo 'backup_veterinaria.sql' se generó correctamente en el directorio raíz.", 
                "Backup Exitoso", 
                JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, 
                "Error al generar el backup: " + e.getMessage(), 
                "Error de Sistema", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
