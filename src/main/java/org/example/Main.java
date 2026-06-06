package org.example;

import org.example.DAO.h2.EmpleadoEncargadoDAOH2Impl;
import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.controller.LoginControllerImpl;
import org.example.controller.interfaces.LoginController;
import org.example.ui.LoginView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Inicialización de la base de datos (centralizada)
        org.example.DAO.h2.DatabaseInitializer.initialize();

        SwingUtilities.invokeLater(() -> {
            // Inicialización de DAOs
            EmpleadoEncargadoDAO empleadoDAO = new EmpleadoEncargadoDAOH2Impl();

            // Inicialización de Vistas y Controladores
            LoginView loginView = new LoginView();
            LoginController loginController = new LoginControllerImpl(loginView, empleadoDAO);

            loginView.setVisible(true);
        });
    }
}