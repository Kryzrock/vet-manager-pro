package org.example.ui.components;

import com.formdev.flatlaf.FlatClientProperties;
import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;
import net.miginfocom.swing.MigLayout;
import org.example.domain.recomendaciones.*;
import org.kordamp.ikonli.materialdesign2.MaterialDesignC;
import org.kordamp.ikonli.materialdesign2.MaterialDesignP;
import org.kordamp.ikonli.materialdesign2.MaterialDesignT;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

/**
 * VetPetForm: Formulario de detalle para el alta y edición de mascotas.
 * Incluye secciones de Datos Básicos, Datos Físicos, Recomendaciones Polimórficas e Inline Validation labels.
 */
public class VetPetForm extends JPanel {

    private final JTextField txtNombre;
    private final JComboBox<String> cbRaza;
    private final JTextField txtPeso;
    private final DatePicker datePicker;
    private final JComboBox<EspecieItem> cbEspecie;
    private final JComboBox<String> cbEstado;
    private final VetRecommendationPanel recommendationPanel;

    private final JButton btnLimpiar;
    private final JButton btnGuardar;
    private final JButton btnEliminar;

    public VetPetForm() {
        setLayout(new MigLayout("fillx, insets 16 20 16 20, gapy 12", "[fill, grow]"));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1)); // Border Slate-200

        // Título del Formulario
        JLabel lblFormTitle = new JLabel("Registro de Mascota");
        lblFormTitle.setFont(new Font("Inter", Font.BOLD, 16));
        lblFormTitle.setForeground(Color.decode("#0F172A")); // Slate-900
        add(lblFormTitle, "wrap");

        // 1. Panel de Datos Básicos
        JPanel pnlDatosBasicos = new JPanel(new MigLayout("fillx, insets 10 12 10 12, gap 10", "[grow, fill]10[grow, fill]"));
        pnlDatosBasicos.setBackground(Color.WHITE);
        styleCardBorder(pnlDatosBasicos, "DATOS BÁSICOS");

        txtNombre = createStyledTextField("Nombre de la mascota");
        cbEspecie = new JComboBox<>();
        cbEspecie.addItem(new EspecieItem("Perro", RecomendacionPerro::new));
        cbEspecie.addItem(new EspecieItem("Gato", RecomendacionGato::new));
        cbEspecie.addItem(new EspecieItem("Ave", RecomendacionAve::new));

        cbRaza = new JComboBox<>();
        cbRaza.setFont(new Font("Inter", Font.PLAIN, 13));
        cbRaza.setBackground(Color.WHITE);
        
        // DatePicker Setup
        DatePickerSettings dateSettings = new DatePickerSettings();
        dateSettings.setAllowEmptyDates(false);
        dateSettings.setFormatForDatesCommonEra("yyyy-MM-dd");
        datePicker = new DatePicker(dateSettings);
        datePicker.setDateToToday();
        datePicker.setBackground(Color.WHITE);

        // Agregar campos a Datos Básicos
        pnlDatosBasicos.add(createFieldGroup("Nombre", txtNombre, "nombre"), "growx");
        pnlDatosBasicos.add(createFieldGroup("Especie", cbEspecie, "especie"), "growx, wrap");
        pnlDatosBasicos.add(createFieldGroup("Raza", cbRaza, "raza"), "growx");
        pnlDatosBasicos.add(createFieldGroup("Fecha de Nacimiento", datePicker, "fecha"), "growx, wrap");

        add(pnlDatosBasicos, "wrap");

        // 2. Panel de Datos Físicos
        JPanel pnlDatosFisicos = new JPanel(new MigLayout("fillx, insets 10 12 10 12, gap 10", "[grow, fill]10[grow, fill]"));
        pnlDatosFisicos.setBackground(Color.WHITE);
        styleCardBorder(pnlDatosFisicos, "DATOS FÍSICOS");

        txtPeso = createStyledTextField("Peso en Kg (ej. 0.5)");
        cbEstado = new JComboBox<>(new String[]{"Disponible", "Adoptado"});

        pnlDatosFisicos.add(createFieldGroup("Peso (Kg)", txtPeso, "peso"), "growx");
        pnlDatosFisicos.add(createFieldGroup("Estado", cbEstado, "estado"), "growx, wrap");

        add(pnlDatosFisicos, "wrap");

        // 3. Panel de Recomendaciones (Polimorfismo)
        recommendationPanel = new VetRecommendationPanel();
        add(recommendationPanel, "wrap");

        // 4. Panel de Botones de Acción
        JPanel pnlBotones = new JPanel(new MigLayout("insets 0, fillx", "[grow]10[grow]10[grow]"));
        pnlBotones.setOpaque(false);

        btnLimpiar = new JButton("Limpiar", FontIcon.of(MaterialDesignP.PLUS_CIRCLE_OUTLINE, 18, Color.decode("#475569")));
        styleSecondaryButton(btnLimpiar);

        btnGuardar = new JButton("Guardar", FontIcon.of(MaterialDesignC.CHECK_CIRCLE_OUTLINE, 18, Color.WHITE));
        btnGuardar.setBackground(Color.decode("#0EA5E9")); // Sky Blue (Primary)
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Inter", Font.BOLD, 13));
        btnGuardar.setFocusPainted(false);
        btnGuardar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnGuardar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#0EA5E9"), 1),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));

        btnEliminar = new JButton("Eliminar", FontIcon.of(MaterialDesignT.TRASH_CAN_OUTLINE, 18, Color.decode("#EF4444")));
        btnEliminar.setBackground(Color.WHITE);
        btnEliminar.setForeground(Color.decode("#EF4444")); // Rose-500
        btnEliminar.setFont(new Font("Inter", Font.BOLD, 13));
        btnEliminar.setFocusPainted(false);
        btnEliminar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnEliminar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#FCA5A5"), 1), // Rose-300 border
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));

        pnlBotones.add(btnLimpiar, "growx");
        pnlBotones.add(btnGuardar, "growx");
        pnlBotones.add(btnEliminar, "growx");
        add(pnlBotones, "growx, gaptop 10");

        // Lógica de Eventos UI: Actualizar panel de recomendaciones polimórfico y razas al cambiar de especie
        cbEspecie.addActionListener(e -> {
            actualizarRecomendaciones();
            actualizarRazas();
        });
        
        // Cargar recomendaciones y razas iniciales
        actualizarRecomendaciones();
        actualizarRazas();
    }

    private void actualizarRecomendaciones() {
        try {
            EspecieItem selected = (EspecieItem) cbEspecie.getSelectedItem();
            if (selected != null) {
                recommendationPanel.mostrarRecomendacion(selected.crearRecomendacion());
            }
        } catch (Exception ex) {
            System.err.println("Error al actualizar recomendaciones: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void actualizarRazas() {
        try {
            EspecieItem selected = (EspecieItem) cbEspecie.getSelectedItem();
            java.util.Vector<String> razas = new java.util.Vector<>();
            if (selected != null) {
                String especie = selected.getNombre();
                if ("Perro".equalsIgnoreCase(especie)) {
                    razas.add("Mestizo");
                    razas.add("Labrador");
                    razas.add("Caniche");
                    razas.add("Bulldog");
                    razas.add("Ovejero");
                    razas.add("Otro");
                } else if ("Gato".equalsIgnoreCase(especie)) {
                    razas.add("Mestizo");
                    razas.add("Siamés");
                    razas.add("Persa");
                    razas.add("Maine Coon");
                    razas.add("Otro");
                } else if ("Ave".equalsIgnoreCase(especie)) {
                    razas.add("Canario");
                    razas.add("Loro");
                    razas.add("Cacatúa");
                    razas.add("Otro");
                }
            }
            cbRaza.setModel(new DefaultComboBoxModel<>(razas));
        } catch (Exception ex) {
            System.err.println("Error al actualizar razas: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public void setSelectedRaza(String raza) {
        try {
            if (raza == null || raza.isEmpty()) {
                if (cbRaza.getItemCount() > 0) {
                    cbRaza.setSelectedIndex(0);
                }
                return;
            }
            boolean found = false;
            for (int i = 0; i < cbRaza.getItemCount(); i++) {
                if (cbRaza.getItemAt(i).equalsIgnoreCase(raza)) {
                    cbRaza.setSelectedIndex(i);
                    found = true;
                    break;
                }
            }
            if (!found) {
                DefaultComboBoxModel<String> model = (DefaultComboBoxModel<String>) cbRaza.getModel();
                model.addElement(raza);
                cbRaza.setSelectedItem(raza);
            }
        } catch (Exception ex) {
            System.err.println("Error al seleccionar raza: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private final java.util.Map<String, JLabel> errorLabels = new java.util.HashMap<>();

    private JComponent createFieldGroup(String labelText, JComponent field, String fieldId) {
        JPanel group = new JPanel(new MigLayout("insets 0, fillx, wrap 1", "[fill, grow]", "[]2[]2[]"));
        group.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Inter", Font.PLAIN, 12));
        label.setForeground(Color.decode("#64748B")); // Slate-500
        group.add(label);

        group.add(field);

        JLabel errorLabel = new JLabel(" ");
        errorLabel.setFont(new Font("Inter", Font.PLAIN, 11));
        errorLabel.setForeground(Color.decode("#EF4444")); // Rose-500 / Danger
        errorLabel.setVisible(false);
        errorLabels.put(fieldId, errorLabel);
        group.add(errorLabel);

        return group;
    }

    public void showFieldError(String fieldId, String msg) {
        JLabel err = errorLabels.get(fieldId);
        if (err != null) {
            err.setText(msg);
            err.setVisible(true);
            revalidate();
            repaint();
        }
    }

    public void clearErrors() {
        for (JLabel err : errorLabels.values()) {
            err.setVisible(false);
        }
        revalidate();
        repaint();
    }

    private JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField();
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeholder);
        field.setFont(new Font("Inter", Font.PLAIN, 13));
        field.setForeground(Color.decode("#0F172A")); // Slate-900
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        return field;
    }

    private void styleSecondaryButton(JButton button) {
        button.setBackground(Color.WHITE);
        button.setForeground(Color.decode("#0F172A"));
        button.setFont(new Font("Inter", Font.PLAIN, 13));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));
    }

    private void styleCardBorder(JPanel panel, String title) {
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#F1F5F9"), 1),
                title,
                TitledBorder.LEADING,
                TitledBorder.TOP,
                new Font("Inter", Font.BOLD, 10),
                Color.decode("#94A3B8") // Slate-400
        ));
    }

    // Getters para interacción externa
    public JTextField getTxtNombre() { return txtNombre; }
    public JComboBox<String> getCbRaza() { return cbRaza; }
    public JTextField getTxtPeso() { return txtPeso; }
    public DatePicker getDatePicker() { return datePicker; }
    public JComboBox<EspecieItem> getCbEspecie() { return cbEspecie; }
    public JComboBox<String> getCbEstado() { return cbEstado; }
    public VetRecommendationPanel getRecommendationPanel() { return recommendationPanel; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnEliminar() { return btnEliminar; }
}
