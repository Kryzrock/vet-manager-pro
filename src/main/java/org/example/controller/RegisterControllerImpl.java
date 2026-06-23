package org.example.controller;

import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.controller.interfaces.RegistrerController;
import org.example.models.EmpleadoEncargado;
import org.example.ui.RegisterView;

import javax.swing.*;

public class RegisterControllerImpl implements RegistrerController {

    private RegisterView registerView;
    private EmpleadoEncargadoDAO empleadoEncargadoDAO;
    public RegisterControllerImpl(RegisterView registerView, EmpleadoEncargadoDAO empleadoEncargadoDAO) {
        this.registerView = registerView;
        this.empleadoEncargadoDAO = empleadoEncargadoDAO;

        registerView.getBtnRegistrar().addActionListener(e -> registrar());
    }

    @Override
    public void registrar(){
        String nombre = registerView.getNombre();
        String username = registerView.getUsername();
        int dni = registerView.getDni();
        String password = registerView.getPassword();

        if(nombre.isEmpty() || username.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
         return;
        }
        EmpleadoEncargado empleado = new EmpleadoEncargado(nombre, username, dni, password);
        empleadoEncargadoDAO.guardarEmpleadoEncargado(empleado);

        JOptionPane.showMessageDialog(registerView, "Empleado registrado correctamente");

        registerView.cerrar();

    }

}
