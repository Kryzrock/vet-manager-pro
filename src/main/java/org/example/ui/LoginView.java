package org.example.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {

    private JTextField username;
    private JPasswordField password;
    private JButton login;
    private JButton register;

    public LoginView() {
        setTitle("Veterinaria - Acceso");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con margen
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(new EmptyBorder(40, 40, 40, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Título
        JLabel titleLabel = new JLabel("Iniciar Sesión", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 30, 0);
        mainPanel.add(titleLabel, gbc);

        // Usuario
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(5, 5, 5, 5);
        mainPanel.add(new JLabel("Usuario:"), gbc);

        username = new JTextField(15);
        gbc.gridx = 1;
        mainPanel.add(username, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(new JLabel("Contraseña:"), gbc);

        password = new JPasswordField(15);
        gbc.gridx = 1;
        mainPanel.add(password, gbc);

        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        login = new JButton("Login");
        login.setPreferredSize(new Dimension(100, 35));
        register = new JButton("Registrarse");
        register.setPreferredSize(new Dimension(110, 35));
        
        buttonPanel.add(login);
        buttonPanel.add(register);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 0, 0, 0);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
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
