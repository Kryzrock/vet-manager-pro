package org.example.ui;

import com.formdev.flatlaf.FlatClientProperties;
import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;
import net.miginfocom.swing.MigLayout;
import org.example.ui.components.VetDataTable;
import org.kordamp.ikonli.materialdesign2.MaterialDesignC;
import org.kordamp.ikonli.materialdesign2.MaterialDesignP;
import org.kordamp.ikonli.materialdesign2.MaterialDesignT;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * MascotasView: Vista principal para el CRUD de Mascotas.
 * Implementa el Design System V2 con MigLayout y Validación Inline.
 */
public class MascotasView extends JPanel {

    private JTextField txtNombre, txtRaza, txtPeso;
    private DatePicker datePicker;
    private JComboBox<String> cbEspecie;
    private VetDataTable dataTable;
    private JButton btnGuardar, btnLimpiar, btnEliminar;
    
    // Mapa para gestionar etiquetas de error dinámicamente
    private final Map<String, JLabel> errorLabels = new HashMap<>();

    public MascotasView() {
        setLayout(new MigLayout("fill, insets 24", "[350!]24[grow, fill]", "fill"));
        setBackground(new Color(248, 250, 262)); // Slate-50 background

        initFormPanel();
        initTablePanel();
    }

    private void initFormPanel() {
        JPanel formCard = new JPanel(new MigLayout("fillx, insets 20", "[fill, grow]", "[]15[]10[]15[]10[]15[]10[]15[]10[]15[]10[]30[]"));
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
        
        DatePickerSettings dateSettings = new DatePickerSettings();
        dateSettings.setAllowEmptyDates(false);
        dateSettings.setFormatForDatesCommonEra("yyyy-MM-dd");
        datePicker = new DatePicker(dateSettings);
        datePicker.setDateToToday();
        datePicker.getComponentDateTextField().putClientProperty(FlatClientProperties.STYLE, "arc: 8;");

        txtPeso = createStyledTextField("Peso en Kg");

        addFormField(formCard, "Nombre", txtNombre, "nombre");
        addFormField(formCard, "Especie", cbEspecie, "especie");
        addFormField(formCard, "Raza", txtRaza, "raza");
        addFormField(formCard, "Fecha de Nacimiento", datePicker, "fecha");
        addFormField(formCard, "Peso", txtPeso, "peso");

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

    private void addFormField(JPanel panel, String labelText, JComponent component, String fieldId) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Inter", Font.PLAIN, 13));
        label.setForeground(new Color(71, 85, 105)); // Slate-600
        panel.add(label, "wrap");
        panel.add(component, "growx, wrap");
        
        JLabel errorLabel = new JLabel("Error message");
        errorLabel.setFont(new Font("Inter", Font.PLAIN, 11));
        errorLabel.setForeground(new Color(239, 68, 68)); // Red-500
        errorLabel.setVisible(false);
        errorLabels.put(fieldId, errorLabel);
        panel.add(errorLabel, "wrap, gapbottom 5");
    }

    public void showFieldError(String fieldId, String message) {
        JLabel lbl = errorLabels.get(fieldId);
        if (lbl != null) {
            lbl.setText(message);
            lbl.setVisible(true);
            revalidate();
        }
    }

    public void clearErrors() {
        errorLabels.values().forEach(lbl -> lbl.setVisible(false));
        revalidate();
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

    private JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField();
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeholder);
        field.putClientProperty(FlatClientProperties.STYLE, "arc: 8;");
        field.setMargin(new Insets(5, 10, 5, 10));
        return field;
    }

    // Getters
    public JTextField getTxtNombre() { return txtNombre; }
    public JTextField getTxtRaza() { return txtRaza; }
    public JTextField getTxtPeso() { return txtPeso; }
    public DatePicker getDatePicker() { return datePicker; }
    public JComboBox<String> getCbEspecie() { return cbEspecie; }
    public VetDataTable getDataTable() { return dataTable; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public JButton getBtnEliminar() { return btnEliminar; }
}
