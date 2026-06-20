package org.example.ui.components;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * VetHistoryTable: Panel que contiene la tabla del historial de adopciones.
 * Cumple estrictamente con las reglas de VetDataTable y diseño nativo.
 */
public class VetHistoryTable extends JPanel {

    private final VetDataTable dataTable;
    private final DefaultTableModel model;

    public VetHistoryTable() {
        setLayout(new MigLayout("fill, insets 4 8 8 8", "[fill, grow]", "fill"));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1), // Border Slate-200
                "Historial de Adopciones de la Mascota",
                TitledBorder.LEADING,
                TitledBorder.TOP,
                new Font("Inter", Font.BOLD, 14),
                Color.decode("#0F172A") // Slate-900
        ));

        // Inicializar VetDataTable con constructor vacío (Regla Anti-Alucinaciones)
        dataTable = new VetDataTable();

        // Modelo de tabla no editable por defecto
        String[] columns = {"Fecha", "Adoptante", "Empleado"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        dataTable.setModel(model);

        JScrollPane scrollPane = new JScrollPane(dataTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        add(scrollPane, "grow");
    }

    public VetDataTable getDataTable() {
        return dataTable;
    }

    public DefaultTableModel getModel() {
        return model;
    }
}
