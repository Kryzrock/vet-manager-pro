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
        String[] columnNames = {"Tipo de Entidad", "Nombre / DNI", "Fecha de Registro", "Modificado Por", "Acción"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
        };

        table = new VetDataTable();
        table.setModel(tableModel);

        // Configurar renderizado y edición del botón "Ver"
        table.getColumn("Acción").setCellRenderer(new ButtonRenderer());
        buttonEditor = new ButtonEditor(new JCheckBox(), table);
        table.getColumn("Acción").setCellEditor(buttonEditor);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, "grow, push");
    }

    private ButtonEditor buttonEditor;

    public void setVerButtonCallback(java.util.function.Consumer<Integer> callback) {
        buttonEditor.setClickCallback(callback);
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public VetDataTable getTable() {
        return table;
    }

    static class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setBackground(Color.decode("#0EA5E9"));
            setForeground(Color.WHITE);
            setFont(new Font("Inter", Font.BOLD, 12));
            setFocusPainted(false);
            setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "Ver" : value.toString());
            return this;
        }
    }

    static class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private String label;
        private boolean isClicked;
        private final JTable table;
        private java.util.function.Consumer<Integer> clickCallback;

        public ButtonEditor(JCheckBox checkBox, JTable table) {
            super(checkBox);
            this.table = table;
            button = new JButton();
            button.setOpaque(true);
            button.setBackground(Color.decode("#0EA5E9"));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Inter", Font.BOLD, 12));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
            button.addActionListener(e -> fireEditingStopped());
        }

        public void setClickCallback(java.util.function.Consumer<Integer> clickCallback) {
            this.clickCallback = clickCallback;
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            label = (value == null) ? "Ver" : value.toString();
            button.setText(label);
            isClicked = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isClicked) {
                int modelRow = table.convertRowIndexToModel(table.getEditingRow());
                if (clickCallback != null && modelRow >= 0) {
                    clickCallback.accept(modelRow);
                }
            }
            isClicked = false;
            return label;
        }

        @Override
        public boolean stopCellEditing() {
            isClicked = false;
            return super.stopCellEditing();
        }
    }
}
