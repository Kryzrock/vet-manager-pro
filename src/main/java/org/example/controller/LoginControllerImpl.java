package org.example.controller;

import org.example.DAO.h2.AdopcionDAOH2Impl;
import org.example.DAO.h2.AdoptanteDAOH2Impl;
import org.example.DAO.h2.EmpleadoEncargadoDAOH2Impl;
import org.example.DAO.h2.MascotaDAOH2impl;
import org.example.DAO.interfaces.AdopcionDAO;
import org.example.DAO.interfaces.AdoptanteDAO;
import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.DAO.interfaces.MascotaDAO;
import org.example.controller.interfaces.HomeController;
import org.example.controller.interfaces.LoginController;
import org.example.models.EmpleadoEncargado;
import org.example.models.UserLogeado;
import org.example.service.AdopcionServiceImpl;
import org.example.service.interfaces.AdopcionService;
import org.example.ui.HomeView;
import org.example.ui.LoginView;
import org.example.ui.RegisterView;

import javax.swing.*;

public class LoginControllerImpl implements LoginController {

    private LoginView loginView;
    private EmpleadoEncargadoDAO empleadoDAO;

    public LoginControllerImpl(LoginView view, EmpleadoEncargadoDAO empleadoDAO) {
        this.loginView = view;
        this.empleadoDAO = empleadoDAO;

        view.setLoginAction(e -> insertarLogin());
        view.setRegistroAction(e -> abrirRegistro());
    }

    @Override
    public void insertarLogin() {
        String username = loginView.getUsername();
        String password = loginView.getPassword();

        EmpleadoEncargado empleado = empleadoDAO.autenticar(username, password);

        if (empleado != null) {
            UserLogeado.getInstance().setEmpleadoEncargado(empleado);
            loginView.cerrar();

            HomeView menu = new HomeView();
            
            // Inicialización de DAOs y Servicios para Adopción
            AdoptanteDAO adoptanteDAO = new AdoptanteDAOH2Impl();
            MascotaDAO mascotaDAO = new MascotaDAOH2impl();
            AdopcionDAO adopcionDAO = new AdopcionDAOH2Impl(adoptanteDAO, empleadoDAO, mascotaDAO);
            AdopcionService adopcionService = new AdopcionServiceImpl(adopcionDAO, adoptanteDAO, mascotaDAO);

            new HomeControllerImpl(menu, adopcionService);
            menu.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(loginView, "Credenciales inválidas o usuario no encontrado.");
            // Opcional: abrirRegistro() si se desea mantener el flujo original ante fallo
        }
    }

    @Override
    public void abrirRegistro() {
        RegisterView registerView = new RegisterView();
        // Nota: Se asume que RegisterControllerImpl también se refactorizará para usar el DAO
        new RegisterControllerImpl(registerView, null); 
        registerView.setVisible(true);
    }
}
