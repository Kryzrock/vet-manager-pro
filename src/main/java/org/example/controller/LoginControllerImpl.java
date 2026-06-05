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
    private EmpleadoEncargado empleadoEncargado;
    private EmpleadoEncargadoDAO empleadoDAO;

    public LoginControllerImpl(LoginView view, EmpleadoEncargado empleadoEncargado) {
        this.loginView = view;
        this.empleadoEncargado = empleadoEncargado;

        view.setLoginAction(e -> insertarLogin());
        view.setRegistroAction(e -> abrirRegistro());

    }

    @Override
    public void insertarLogin() {
        String username = loginView.getUsername();
        String password = loginView.getPassword();

        EmpleadoEncargadoDAO dao = new EmpleadoEncargadoDAOH2Impl();
        empleadoEncargado = dao.buscarEmpleadoEncargadoPorNombre(username);


        if (empleadoEncargado == null) {
            JOptionPane.showMessageDialog(loginView, "Usuario no encontrado");

            abrirRegistro();
            return;
        }

        if (!empleadoEncargado.getPassword().equals(password)) {
            JOptionPane.showMessageDialog(loginView, "Contraseña incorrecta");
            return;
        }

        UserLogeado.getInstance().setEmpleadoEncargado(empleadoEncargado);
        loginView.cerrar();

        HomeView menu = new HomeView();
        new HomeControllerImpl(menu);
        menu.setVisible(true);

    }

    @Override
    public void abrirRegistro() {
        RegisterView registerView = new RegisterView();
        new RegisterControllerImpl(registerView, empleadoEncargado);
        registerView.setVisible(true);

    }
}
