package org.example.controller;

import org.example.DAO.interfaces.AdopcionDAO;
import org.example.DAO.interfaces.MascotaDAO;
import org.example.domain.recomendaciones.EspecieItem;
import org.example.models.Adopcion;
import org.example.models.Mascotas.Ave;
import org.example.models.Mascotas.Gato;
import org.example.models.Mascotas.Mascota;
import org.example.models.Mascotas.Perro;
import org.example.ui.MascotasMasterDetailView;
import org.example.ui.components.VetPetForm;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/**
 * MascotasMasterDetailControllerImpl: Controlador que orquesta la navegación Master-Detail,
 * filtros de búsqueda en tiempo real, persistencia polimórfica y validaciones inline.
 */
public class MascotasMasterDetailControllerImpl {

    private final MascotaDAO mascotaDAO;
    private final AdopcionDAO adopcionDAO;
    private final MascotasMasterDetailView view;

    private List<Mascota> todasLasMascotas;
    private boolean isUpdatingSelection = false;

    public MascotasMasterDetailControllerImpl(MascotaDAO mascotaDAO, AdopcionDAO adopcionDAO, MascotasMasterDetailView view) {
        this.mascotaDAO = mascotaDAO;
        this.adopcionDAO = adopcionDAO;
        this.view = view;
        this.todasLasMascotas = new ArrayList<>();

        initController();
    }

    private void initController() {
        // Enlazar eventos de botones
        view.getActionToolbar().setNuevaMascotaAction(e -> limpiarFormulario());
        view.getPetForm().getBtnLimpiar().addActionListener(e -> limpiarFormulario());
        view.getPetForm().getBtnGuardar().addActionListener(e -> guardarMascota());
        view.getPetForm().getBtnEliminar().addActionListener(e -> eliminarMascota());

        // Enlazar selección de lista
        view.getPetList().getList().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !isUpdatingSelection) {
                mostrarDetalleSeleccionado();
            }
        });

        // Enlazar búsqueda instantánea en tiempo real
        view.getSearchBar().getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filtrarMascotas(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filtrarMascotas(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filtrarMascotas(); }
        });

        // Cargar datos iniciales
        cargarMascotas();
    }

    /**
     * Carga las mascotas del DAO, actualiza la caché local y refresca la lista.
     */
    private void cargarMascotas() {
        SwingUtilities.invokeLater(() -> {
            todasLasMascotas = mascotaDAO.obtenerMascotas();
            filtrarMascotas();
        });
    }

    /**
     * Filtra la lista de mascotas según la búsqueda y actualiza el componente VetPetList.
     */
    private void filtrarMascotas() {
        SwingUtilities.invokeLater(() -> {
            String query = view.getSearchBar().getSearchText().toLowerCase();
            DefaultListModel<Mascota> listModel = view.getPetList().getModel();
            
            // Guardar selección previa
            Mascota anteriorSeleccion = view.getPetList().getList().getSelectedValue();
            
            isUpdatingSelection = true;
            listModel.clear();
            
            for (Mascota m : todasLasMascotas) {
                boolean coincide = m.getNombre().toLowerCase().contains(query)
                        || (m.getRaza() != null && m.getRaza().toLowerCase().contains(query))
                        || m.getEspecie().toLowerCase().contains(query);
                if (coincide) {
                    listModel.addElement(m);
                }
            }
            
            view.getPetList().updateView();
            isUpdatingSelection = false;

            // Intentar restaurar selección
            if (anteriorSeleccion != null && listModel.contains(anteriorSeleccion)) {
                view.getPetList().getList().setSelectedValue(anteriorSeleccion, true);
            } else {
                limpiarFormulario();
            }
        });
    }

    /**
     * Vuelca la información de la mascota seleccionada en el formulario de detalle
     * y consulta la base de datos para mostrar el historial de adopciones en el EDT.
     */
    private void mostrarDetalleSeleccionado() {
        Mascota selected = view.getPetList().getList().getSelectedValue();
        if (selected == null) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            try {
                VetPetForm form = view.getPetForm();
                form.clearErrors();

                // Setear campos básicos
                form.getTxtNombre().setText(selected.getNombre());
                form.setSelectedRaza(selected.getRaza());
                form.getTxtPeso().setText(String.valueOf(selected.getPeso()));

                // Setear Fecha
                if (selected.getFechaNacimiento() != null) {
                    java.util.Date d = selected.getFechaNacimiento();
                    LocalDate localDate = (d instanceof java.sql.Date)
                            ? ((java.sql.Date) d).toLocalDate()
                            : new java.util.Date(d.getTime()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    form.getDatePicker().setDate(localDate);
                }

                // Seleccionar Especie polimórfica (esto disparará el ActionListener del combo)
                JComboBox<EspecieItem> cbE = form.getCbEspecie();
                for (int i = 0; i < cbE.getItemCount(); i++) {
                    EspecieItem item = cbE.getItemAt(i);
                    if (item.getNombre().equalsIgnoreCase(selected.getEspecie())) {
                        cbE.setSelectedItem(item);
                        break;
                    }
                }

                // Seleccionar Estado basado en la persistencia real de adopción
                boolean adoptada = adopcionDAO.estaMascotaAdoptada(selected.getId());
                form.getCbEstado().setSelectedItem(adoptada ? "Adoptado" : "Disponible");
            } catch (Exception ex) {
                System.err.println("Error al actualizar detalle visual en mostrarDetalleSeleccionado: " + ex.getMessage());
                ex.printStackTrace();
            } finally {
                // Cargar Historial de adopción de la mascota seleccionada (después de la actualización de la UI)
                cargarHistorial(selected.getId());
            }
        });
    }

    /**
     * Consulta el historial de adopciones y lo plasma en el VetHistoryTable.
     */
    private void cargarHistorial(int mascotaId) {
        try {
            List<Adopcion> adopciones = adopcionDAO.buscarPorMascotaId(mascotaId);
            SwingUtilities.invokeLater(() -> {
                try {
                    DefaultTableModel tableModel = view.getHistoryTable().getModel();
                    tableModel.setRowCount(0);
                    for (Adopcion a : adopciones) {
                        String fecha = a.getFechaAdopcion() != null ? a.getFechaAdopcion().toString() : "N/A";
                        String adoptante = a.getAdoptante() != null ? a.getAdoptante().getNombre() : "N/A";
                        String empleado = a.getEmpleadoEncargado() != null ? a.getEmpleadoEncargado().getNombre() : "N/A";
                        tableModel.addRow(new Object[]{fecha, adoptante, empleado});
                    }
                } catch (Exception ex) {
                    System.err.println("Error al actualizar la tabla de historial en el EDT: " + ex.getMessage());
                    ex.printStackTrace();
                }
            });
        } catch (Exception ex) {
            System.err.println("Error al consultar el historial de adopciones en el DAO: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    /**
     * Valida y procesa el guardado de la mascota, determinando si es un INSERT o un UPDATE.
     */
    private void guardarMascota() {
        VetPetForm form = view.getPetForm();
        form.clearErrors();

        String nombre = form.getTxtNombre().getText().trim();
        String raza = (form.getCbRaza().getSelectedItem() != null) ? ((String) form.getCbRaza().getSelectedItem()).trim() : "";
        String pesoStr = form.getTxtPeso().getText().trim();
        EspecieItem especieItem = (EspecieItem) form.getCbEspecie().getSelectedItem();
        LocalDate localDate = form.getDatePicker().getDate();

        boolean hasError = false;

        if (nombre.isEmpty()) {
            form.showFieldError("nombre", "El nombre es obligatorio.");
            hasError = true;
        }

        if (raza.isEmpty()) {
            form.showFieldError("raza", "La raza es obligatoria.");
            hasError = true;
        }

        if (localDate == null) {
            form.showFieldError("fecha", "La fecha de nacimiento es inválida.");
            hasError = true;
        }

        double peso = 0;
        try {
            if (pesoStr.isEmpty()) {
                form.showFieldError("peso", "El peso es obligatorio.");
                hasError = true;
            } else {
                pesoStr = pesoStr.replace(',', '.');
                peso = Double.parseDouble(pesoStr);
                if (peso <= 0) {
                    form.showFieldError("peso", "El peso debe ser mayor a 0.");
                    hasError = true;
                }
            }
        } catch (NumberFormatException e) {
            form.showFieldError("peso", "Formato de peso numérico inválido.");
            hasError = true;
        }

        if (hasError) {
            return;
        }

        java.util.Date fechaNac = java.util.Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Mascota selected = view.getPetList().getList().getSelectedValue();

        try {
            Mascota mascotaAGuardar;
            String especieStr = especieItem.getNombre();

            // Construcción polimórfica según la selección
            if ("Perro".equalsIgnoreCase(especieStr)) {
                mascotaAGuardar = (selected == null) 
                        ? new Perro(nombre, raza, fechaNac, peso)
                        : new Perro(selected.getId(), nombre, raza, fechaNac, peso);
            } else if ("Gato".equalsIgnoreCase(especieStr)) {
                mascotaAGuardar = (selected == null) 
                        ? new Gato(nombre, raza, fechaNac, peso)
                        : new Gato(selected.getId(), nombre, raza, fechaNac, peso);
            } else {
                mascotaAGuardar = (selected == null) 
                        ? new Ave(nombre, raza, fechaNac, peso)
                        : new Ave(selected.getId(), nombre, raza, fechaNac, peso);
            }

            if (selected == null) {
                // Registrar nueva mascota
                mascotaDAO.guardarMascota(mascotaAGuardar);
                JOptionPane.showMessageDialog(view, "Mascota registrada con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                // Actualizar mascota existente
                mascotaDAO.actualizarMascota(mascotaAGuardar, selected.getId());
                JOptionPane.showMessageDialog(view, "Mascota actualizada con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }

            limpiarFormulario();
            cargarMascotas();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error de persistencia: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Elimina la mascota seleccionada pidiendo confirmación previa.
     */
    private void eliminarMascota() {
        Mascota selected = view.getPetList().getList().getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una mascota de la lista para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view, 
                "¿Está seguro de que desea eliminar a " + selected.getNombre() + "?", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                mascotaDAO.borrarMascota(selected.getId());
                JOptionPane.showMessageDialog(view, "Mascota eliminada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
                cargarMascotas();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(view, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Limpia todos los campos del detalle del formulario, el historial y deselecciona la lista.
     */
    private void limpiarFormulario() {
        SwingUtilities.invokeLater(() -> {
            isUpdatingSelection = true;
            view.getPetList().getList().clearSelection();
            isUpdatingSelection = false;

            VetPetForm form = view.getPetForm();
            form.clearErrors();
            form.getTxtNombre().setText("");
            form.setSelectedRaza("");
            form.getTxtPeso().setText("");
            form.getDatePicker().setDateToToday();
            form.getCbEspecie().setSelectedIndex(0);
            form.getCbEstado().setSelectedIndex(0);

            view.getHistoryTable().getModel().setRowCount(0);
        });
    }

    public void seleccionarMascotaPorNombre(String nombre) {
        SwingUtilities.invokeLater(() -> {
            JList<Mascota> list = view.getPetList().getList();
            ListModel<Mascota> model = list.getModel();
            for (int i = 0; i < model.getSize(); i++) {
                Mascota m = model.getElementAt(i);
                if (m.getNombre().equalsIgnoreCase(nombre)) {
                    list.setSelectedIndex(i);
                    list.ensureIndexIsVisible(i);
                    break;
                }
            }
        });
    }
}
