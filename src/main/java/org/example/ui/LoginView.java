package org.example.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {

    private JTextField username;
    private JPasswordField password;
    private JButton login;
    private JButton register;

    public LoginView() {
        setTitle("Bienvenido a la veterinaria");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,2,10,10));

        add(new JLabel("Usuario:"));
        username = new JTextField();

        add(new JLabel("Password:"));
        password = new JPasswordField();

        login = new JButton("Login");
        register = new JButton("Registro");

        panel.add(username);
        panel.add(password);
        panel.add(login);
        panel.add(register);

        add(panel);
    }

    public String getUsername() { return username.getText(); }
    public String getPassword() { return new String(password.getPassword()); }


    public void cerrar() {
        dispose();
    }

    public void setLoginAction(ActionListener listener) {
        login.addActionListener(listener);
    }

    public void setRegistroAction(ActionListener listener) {
        register.addActionListener(listener);
    }
}
