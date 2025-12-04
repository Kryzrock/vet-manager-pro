package org.example.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RegisterView extends JFrame {
    private JTextField txtnombre;
    private JTextField username;
    private JTextField dni;
    private JPasswordField password;
    private JButton btnRegistrar;

    public RegisterView() {
        setTitle("Registro de Empleado");
        setSize(400,400);
        setLayout(new GridLayout(5,2,10,10));
        setLocationRelativeTo(null);

        add(new JLabel("Nombre:"));
        txtnombre = new JTextField();
        add(txtnombre);

        add(new JLabel("Usuario:"));
        username = new JTextField();
        add(username);

        add(new JLabel("DNI:"));
        dni = new JTextField();
        add(dni);

        add(new JLabel("Password:"));
        password = new JPasswordField();
        add(password);

        btnRegistrar = new JButton("Registrar");
        add(btnRegistrar);

    }

    public String getNombre(){ return txtnombre.getText(); }
    public String getUsername(){ return username.getText(); }
    public String getPassword(){ return new String(password.getPassword()); }
    public int getDni(){ return Integer.parseInt(dni.getText()); }


    public void setRegistrarAction(ActionListener listener){btnRegistrar.addActionListener(listener);}

    public void cerrar(){dispose();}

}
