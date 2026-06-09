package org.example.ui.components;

import com.formdev.flatlaf.FlatClientProperties;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * VetDataTable: Extensión de JTable con el Design System V2.
 * Optimizado para legibilidad y estética moderna.
 */
public class VetDataTable extends JTable {

    public VetDataTable() {
        setRowHeight(35);
        setShowVerticalLines(false);
        setGridColor(new Color(241, 245, 249)); // Slate-100
        setSelectionBackground(new Color(241, 245, 249)); // Slate-100
        setSelectionForeground(new Color(15, 23, 42)); // Slate-900
        setFont(new Font("Inter", Font.PLAIN, 13));
        
        // Configuración del Header
        JTableHeader header = getTableHeader();
        header.setReorderingAllowed(false);
        header.setFont(new Font("Inter", Font.BOLD, 13));
        header.setBackground(Color.WHITE);
        header.setForeground(new Color(100, 116, 139)); // Slate-500
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 232, 240)));

        // Estilo Shadcn UI para la tabla
        putClientProperty(FlatClientProperties.STYLE, "" +
                "showHorizontalLines: true;" +
                "intercellSpacing: 0,0;" +
                "selectionArc: 5;");
                
        // Alineación y padding de celdas
        setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return this;
            }
        });
    }
}
