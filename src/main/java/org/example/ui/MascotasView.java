package org.example.ui;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;
import org.example.ui.components.VetDataTable;
import org.kordamp.ikonli.materialdesign2.MaterialDesignC;
import org.kordamp.ikonli.materialdesign2.MaterialDesignP;
import org.kordamp.ikonli.materialdesign2.MaterialDesignT;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * MascotasView: Vista principal para el CRUD de Mascotas.
 * Implementa el Design System V2 con MigLayout.
 */
public class MascotasView extends JPanel {

    private JTextField txtNombre, txtRaza, txtFechaNac, txtPeso;
    private JComboBox<String> cbEspecie;
    private VetDataTable dataTable;
    private JButton btnGuardar, btnLimpiar, btnEliminar;

    public MascotasView() {
        setLayout(new MigLayout("fill, insets 24", "[350!]24[grow, fill]", "fill"));
        setBackground(new Color(248, 250, 262)); // Slate-50 background

        initFormPanel();
        initTablePanel();
    }

    private void initFormPanel() {
        JPanel formCard = new JPanel(new MigLayout("fillx, insets 20", "[fill, grow]", "[]15[]10[]15[]10[]15[]10[]15[]10[]30[]"));
        formCard.setBackground(Color.WHITE);
        formCard.putClientProperty(FlatClientProperties.STYLE, "arc: 12; borderWidth: 1; borderColor: #e2e8f0;");

        // Header del Formulario
        JLabel title = new JLabel("Registro de Mascota");
        title.setFont(new Font("Inter", Font.BOLD, 16));
        formCard.add(title, "wrap");

        // Campos
        txtNombre = createStyledTextField("Nombre de la mascota");
        cbEspecie = new JComboBox<>(new String[]{"Perro", "Gato"});
        cbEspecie.putClientProperty(FlatClientProperties.STYLE, "arc: 8;");
        
        txtRaza = createStyledTextField("Raza (ej. Labrador, Persa)");
        txtFechaNac = createStyledTextField("YYYY-MM-DD");
        txtPeso = createStyledTextField("Peso en Kg");

        addFormField(formCard, "Nombre", txtNombre);
        addFormField(formCard, "Especie", cbEspecie);
        addFormField(formCard, "Raza", txtRaza);
        addFormField(formCard, "Fecha de Nacimiento", txtFechaNac);
        addFormField(formCard, "Peso", txtPeso);

        // Botones
        JPanel btnPanel = new JPanel(new MigLayout("insets 0, fillx", "[grow]10[grow]"));
        btnPanel.setOpaque(false);

        btnGuardar = new JButton("Guardar", FontIcon.of(MaterialDesignC.CHECK_CIRCLE_OUTLINE, 18, Color.WHITE));
        btnGuardar.setBackground(new Color(37, 99, 235)); // Blue-600
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.putClientProperty(FlatClientProperties.STYLE, "arc: 8; borderWidth: 0; focusWidth: 0;");

        btnLimpiar = new JButton("Limpiar", FontIcon.of(MaterialDesignP.PLUS_CIRCLE_OUTLINE, 18, new Color(71, 85, 105)));
        btnLimpiar.putClientProperty(FlatClientProperties.STYLE, "arc: 8;");

        btnEliminar = new JButton("Eliminar", FontIcon.of(MaterialDesignT.TRASH_CAN_OUTLINE, 18, new Color(220, 38, 38)));
        btnEliminar.setForeground(new Color(220, 38, 38));
        btnEliminar.putClientProperty(FlatClientProperties.STYLE, "arc: 8; borderColor: #fca5a5;");

        btnPanel.add(btnLimpiar, "growx");
        btnPanel.add(btnGuardar, "growx, wrap");
        btnPanel.add(btnEliminar, "growx, span 2, gaptop 10");

        formCard.add(btnPanel, "growx");

        add(formCard, "north");
    }

    private void initTablePanel() {
        JPanel tableCard = new JPanel(new MigLayout("fill, insets 0", "[fill, grow]", "fill"));
        tableCard.setBackground(Color.WHITE);
        tableCard.putClientProperty(FlatClientProperties.STYLE, "arc: 12; borderWidth: 1; borderColor: #e2e8f0;");

        String[] columns = {"ID", "Nombre", "Especie", "Raza", "Peso"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        dataTable = new VetDataTable();
        dataTable.setModel(model);

        JScrollPane scrollPane = new JScrollPane(dataTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        tableCard.add(scrollPane);
        add(tableCard, "grow");
    }

    private void addFormField(JPanel panel, String labelText, JComponent component) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Inter", Font.MEDIUM, 13));
        label.setForeground(new Color(71, 85, 105)); // Slate-600
        panel.add(label, "wrap");
        panel.add(component, "growx, wrap");
    }

    private JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField();
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeholder);
        field.putClientProperty(FlatClientProperties.STYLE, "arc: 8;");
        field.setMargin(new Insets(5, 10, 5, 10));
        return field;
    }
}
