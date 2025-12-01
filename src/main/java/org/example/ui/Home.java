package org.example.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Home extends JFrame {


    public Home() {
        setTitle("Menu Principal");
        setSize(400, 400);
        setLayout(new GridLayout(4,1));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton btnMascotas = new JButton("Mascotas");
        JButton btnEmpleado = new JButton("Empleado");
        JButton btnAdopcion = new JButton("Adopcion");
        JButton btnAdoptante = new JButton("Adoptante");
        add(btnMascotas);
        add(btnEmpleado);
        add(btnAdopcion);
        add(btnAdoptante);
    }
    public void setBtnMascotas(ActionListener a) {}
//public void setRegistrarAdopcionAction(ActionListener listener) { btnRegistrarAdopcion.addActionListener(listener); }
}

