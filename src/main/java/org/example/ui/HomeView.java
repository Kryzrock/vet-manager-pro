package org.example.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HomeView extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel panelHome = new JPanel(cardLayout);

    public HomeView() {
        setTitle("Veterinaria - Menú Principal");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnMascotas = new JButton("Mascotas");
        JButton btnEmpleado = new JButton("Empleado");
        JButton btnAdopcion = new JButton("Adopcion");
        JButton btnAdoptante = new JButton("Adoptante");

        panelHome.add(btnMascotas);
        panelHome.add(btnEmpleado);
        panelHome.add(btnAdopcion);
        panelHome.add(btnAdoptante);

        add(panelHome);
        setVisible(true);

    }

}

