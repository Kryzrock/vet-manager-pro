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
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Backup SQL");
        fileChooser.setSelectedFile(new java.io.File("backup_veterinaria.sql"));

        int userSelection = fileChooser.showSaveDialog(view);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            String destPath = fileToSave.getAbsolutePath();
            try {
                backupDAO.generarBackupSQL(destPath);
                JOptionPane.showMessageDialog(view, 
                    "El archivo de backup se generó correctamente en:\n" + destPath, 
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
}
