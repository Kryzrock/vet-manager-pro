package org.example.ui.components;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.materialdesign2.MaterialDesignM;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * VetSearchBar: Componente de búsqueda de alta fidelidad para el módulo de Mascotas.
 * Diseño Shadcn UI con bordes limpios, iconos integrados y campo de texto estilizado.
 */
public class VetSearchBar extends JPanel {

    private final JTextField txtBuscar;
    private final JButton btnBuscar;

    public VetSearchBar() {
        setLayout(new MigLayout("insets 0, fillx", "[grow]10[]", "center"));
        setOpaque(false); // Transparente para heredar el fondo del contenedor

        // Campo de Texto de Búsqueda
        txtBuscar = new JTextField();
        txtBuscar.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar mascota...");
        txtBuscar.setBackground(Color.WHITE);
        txtBuscar.setForeground(Color.decode("#0F172A")); // Slate-900
        txtBuscar.setFont(new Font("Inter", Font.PLAIN, 13));
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1), // Border Slate-200
                BorderFactory.createEmptyBorder(8, 12, 8, 12) // Padding interno nativo
        ));

        // Botón Buscar
        btnBuscar = new JButton(FontIcon.of(MaterialDesignM.MAGNIFY, 18, Color.decode("#64748B")));
        btnBuscar.setBackground(Color.WHITE);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnBuscar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1), // Border Slate-200
                BorderFactory.createEmptyBorder(8, 12, 8, 12) // Padding interno
        ));

        add(txtBuscar, "growx");
        add(btnBuscar, "shrinkx");
    }

    // Obtener texto ingresado
    public String getSearchText() {
        return txtBuscar.getText().trim();
    }

    // Registrar acción de búsqueda (ej. al hacer click en el botón o pulsar Enter)
    public void setSearchAction(ActionListener listener) {
        btnBuscar.addActionListener(listener);
        txtBuscar.addActionListener(listener); // Permite buscar con Enter
    }

    // Permitir escucha de cambios en tiempo real (KeyAdapter o DocumentListener)
    public JTextField getSearchField() {
        return txtBuscar;
    }

    public JButton getBtnBuscar() {
        return btnBuscar;
    }
}
