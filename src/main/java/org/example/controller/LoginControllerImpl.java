package org.example.controller;

import org.example.DAO.h2.EmpleadoEncargadoDAOH2Impl;
import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.controller.interfaces.HomeController;
import org.example.controller.interfaces.LoginController;
import org.example.models.EmpleadoEncargado;
import org.example.models.UserLogeado;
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
            new HomeControllerImpl(menu);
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
