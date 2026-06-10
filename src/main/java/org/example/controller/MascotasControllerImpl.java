package org.example.controller;

import org.example.DAO.interfaces.MascotaDAO;
import org.example.models.Mascotas.Gato;
import org.example.models.Mascotas.Mascota;
import org.example.models.Mascotas.Perro;
import org.example.ui.MascotasView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

/**
 * MascotasControllerImpl: Orquestador MVC para la gestión de Mascotas.
 * Maneja la lógica polimórfica y validación inline.
 */
public class MascotasControllerImpl {

    private final MascotasView view;
    private final MascotaDAO mascotaDAO;

    public MascotasControllerImpl(MascotasView view, MascotaDAO mascotaDAO) {
        this.view = view;
        this.mascotaDAO = mascotaDAO;
        initController();
    }

    private void initController() {
        view.getBtnGuardar().addActionListener(e -> guardarMascota());
        view.getBtnLimpiar().addActionListener(e -> limpiarFormulario());
        view.getBtnEliminar().addActionListener(e -> eliminarMascota());
        cargarTabla();
    }

    public void cargarTabla() {
        DefaultTableModel model = (DefaultTableModel) view.getDataTable().getModel();
        model.setRowCount(0);

        List<Mascota> mascotas = mascotaDAO.obtenerMascotas();
        for (Mascota m : mascotas) {
            model.addRow(new Object[]{
                    m.getId(),
                    m.getNombre(),
                    m.getEspecie(),
                    m.getRaza(),
                    m.getPeso() + " kg"
            });
        }
    }

    private void guardarMascota() {
        view.clearErrors();
        boolean hasError = false;

        String nombre = view.getTxtNombre().getText().trim();
        String raza = view.getTxtRaza().getText().trim();
        String pesoStr = view.getTxtPeso().getText().trim();
        String especie = (String) view.getCbEspecie().getSelectedItem();
        LocalDate localDate = view.getDatePicker().getDate();

        // Validaciones Inline
        if (nombre.isEmpty()) {
            view.showFieldError("nombre", "El nombre es obligatorio");
            hasError = true;
        }
        if (raza.isEmpty()) {
            view.showFieldError("raza", "La raza es obligatoria");
            hasError = true;
        }
        if (localDate == null) {
            view.showFieldError("fecha", "Seleccione una fecha válida");
            hasError = true;
        }
        
        double peso = 0;
        try {
            if (pesoStr.isEmpty()) {
                view.showFieldError("peso", "El peso es obligatorio");
                hasError = true;
            } else {
                peso = Double.parseDouble(pesoStr);
                if (peso <= 0) {
                    view.showFieldError("peso", "El peso debe ser mayor a 0");
                    hasError = true;
                }
            }
        } catch (NumberFormatException ex) {
            view.showFieldError("peso", "Formato numérico inválido");
            hasError = true;
        }

        if (hasError) return;

        try {
            Date fechaNac = Date.valueOf(localDate);
            Mascota nuevaMascota;
            
            if ("Perro".equalsIgnoreCase(especie)) {
                nuevaMascota = new Perro(nombre, raza, fechaNac, peso);
            } else {
                nuevaMascota = new Gato(nombre, raza, fechaNac, peso);
            }

            mascotaDAO.guardarMascota(nuevaMascota);
            JOptionPane.showMessageDialog(view, "Mascota guardada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            cargarTabla();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al guardar en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarMascota() {
        int selectedRow = view.getDataTable().getSelectedRow();
        if (selectedRow != -1) {
            int id = (int) view.getDataTable().getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(view, "¿Está seguro de eliminar esta mascota?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                mascotaDAO.borrarMascota(id);
                cargarTabla();
            }
        } else {
            JOptionPane.showMessageDialog(view, "Seleccione una mascota de la tabla", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        view.getTxtNombre().setText("");
        view.getTxtRaza().setText("");
        view.getTxtPeso().setText("");
        view.getDatePicker().setDateToToday();
        view.getCbEspecie().setSelectedIndex(0);
        view.clearErrors();
    }
}
