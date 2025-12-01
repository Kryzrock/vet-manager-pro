package org.example.ui;

import org.example.models.Mascotas.Mascota;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MascotasTable extends JFrame {
    public MascotasTable(List<Mascota> mascotas) {
        setTitle("Mascotas");
        setSize(400,400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());

        DefaultTableModel tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Nombre");
        tableModel.addColumn("Fecha de nacimiento");
        tableModel.addColumn("Peso");
        tableModel.addColumn("Tipo");

        for (Mascota mascota : mascotas) {
            Object[] row = {mascota.getId(), mascota.getNombre(),mascota.getFechaNacimiento(),mascota.getPeso(), mascota.getEspecie()};
            tableModel.addRow(row);
        }
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        setContentPane(panel);
        setVisible(true);

    }
}
