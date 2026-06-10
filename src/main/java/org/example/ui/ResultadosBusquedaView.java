package org.example.ui;

import net.miginfocom.swing.MigLayout;
import org.example.ui.components.VetDataTable;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * ResultadosBusquedaView: Vista para mostrar los resultados de la búsqueda global.
 * Sigue el sistema de diseño Shadcn UI.
 */
public class ResultadosBusquedaView extends JPanel {

    private final VetDataTable table;
    private final DefaultTableModel tableModel;

    public ResultadosBusquedaView() {
        setLayout(new MigLayout("fill, insets 20", "[grow]", "[][grow]"));
        setBackground(Color.decode("#F8FAFC")); // Surface color

        // Título de la sección
        JLabel titleLabel = new JLabel("Resultados de Búsqueda");
        titleLabel.setFont(new Font("Inter", Font.BOLD, 24));
        titleLabel.setForeground(Color.decode("#0F172A")); // Text Primary
        add(titleLabel, "wrap, gapbottom 20");

        // Panel para la tabla
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1));

        // Inicializar tabla con el modelo requerido
        String[] columnNames = {"Tipo de Entidad", "Nombre / DNI", "Fecha de Registro", "Modificado Por"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new VetDataTable();
        table.setModel(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, "grow, push");
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public VetDataTable getTable() {
        return table;
    }
}
