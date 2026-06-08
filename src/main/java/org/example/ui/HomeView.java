package org.example.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class HomeView extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JButton btnMascotas;
    private JButton btnAdoptantes;
    private JButton btnAdopciones;
    private JButton btnEmpleados;
    private JButton btnGenerarReporte;

    public HomeView() {
        setTitle("Veterinaria - Sistema de Gestión");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout Principal
        setLayout(new BorderLayout());

        // Panel de Menú Lateral
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(45, 52, 54)); // Color oscuro profesional
        menuPanel.setBorder(new EmptyBorder(30, 20, 30, 20));

        JLabel titleLabel = new JLabel("GESTIÓN");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuPanel.add(titleLabel);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        btnMascotas = createMenuButton("Mascotas");
        btnAdoptantes = createMenuButton("Adoptantes");
        btnAdopciones = createMenuButton("Adopciones");
        btnEmpleados = createMenuButton("Empleados");

        menuPanel.add(btnMascotas);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        menuPanel.add(btnAdoptantes);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        menuPanel.add(btnAdopciones);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        menuPanel.add(btnEmpleados);

        add(menuPanel, BorderLayout.WEST);

        // Panel de Contenido con CardLayout y Márgenes
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Añadir Paneles (Cards)
        contentPanel.add(createPlaceholderPanel("Gestión de Mascotas"), "Mascotas");
        contentPanel.add(createPlaceholderPanel("Gestión de Adoptantes"), "Adoptantes");
        contentPanel.add(createAdopcionesPanel(), "Adopciones");
        contentPanel.add(createPlaceholderPanel("Gestión de Empleados"), "Empleados");

        add(contentPanel, BorderLayout.CENTER);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(160, 45));
        button.setPreferredSize(new Dimension(160, 45));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return button;
    }

    private JPanel createPlaceholderPanel(String title) {
        JPanel panel = new JPanel(new GridBagLayout());
        JLabel label = new JLabel(title);
        label.setFont(new Font("Segoe UI", Font.BOLD, 28));
        panel.add(label);
        return panel;
    }

    private JPanel createAdopcionesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JLabel label = new JLabel("Gestión de Adopciones", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 28));
        label.setBorder(new EmptyBorder(0, 0, 30, 0));
        panel.add(label, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        btnGenerarReporte = new JButton("Generar Reporte CSV");
        btnGenerarReporte.setPreferredSize(new Dimension(200, 50));
        btnGenerarReporte.setFont(new Font("Segoe UI", Font.BOLD, 14));
        centerPanel.add(btnGenerarReporte);
        
        panel.add(centerPanel, BorderLayout.CENTER);
        return panel;
    }

    public void showPanel(String name) {
        cardLayout.show(contentPanel, name);
    }

    public void setMascotasAction(ActionListener listener) {
        btnMascotas.addActionListener(listener);
    }

    public void setAdoptantesAction(ActionListener listener) {
        btnAdoptantes.addActionListener(listener);
    }

    public void setAdopcionesAction(ActionListener listener) {
        btnAdopciones.addActionListener(listener);
    }

    public void setEmpleadosAction(ActionListener listener) {
        btnEmpleados.addActionListener(listener);
    }

    public void setGenerarReporteAction(ActionListener listener) {
        btnGenerarReporte.addActionListener(listener);
    }
}

