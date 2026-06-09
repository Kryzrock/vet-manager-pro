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
 * Maneja la lógica polimórfica y el binding de datos con tipado fuerte.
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
        try {
            String nombre = view.getTxtNombre().getText();
            String raza = view.getTxtRaza().getText();
            String especie = (String) view.getCbEspecie().getSelectedItem();
            double peso = Double.parseDouble(view.getTxtPeso().getText());
            
            // Tipado Fuerte: Recuperación nativa de LocalDate
            LocalDate localDate = view.getDatePicker().getDate();
            Date fechaNac = Date.valueOf(localDate);

            Mascota nuevaMascota;
            
            // Instanciación Polimórfica
            if ("Perro".equalsIgnoreCase(especie)) {
                nuevaMascota = new Perro(nombre, raza, fechaNac, peso);
            } else if ("Gato".equalsIgnoreCase(especie)) {
                nuevaMascota = new Gato(nombre, raza, fechaNac, peso);
            } else {
                throw new IllegalArgumentException("Especie no soportada");
            }

            mascotaDAO.guardarMascota(nuevaMascota);
            JOptionPane.showMessageDialog(view, "Mascota guardada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarFormulario();
            cargarTabla();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "El peso debe ser un valor numérico", "Error de Validación", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
    }
}
