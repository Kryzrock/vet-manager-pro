package org.example.controller;

import org.example.DAO.interfaces.BuscadorDAO;
import org.example.ui.HomeView;
import org.example.ui.ResultadosBusquedaView;
import org.example.ui.components.VetHeader;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

/**
 * BuscadorControllerImpl: Gestiona la lógica de búsqueda global.
 * Conecta el VetHeader, el DAO y la vista de resultados.
 */
public class BuscadorControllerImpl {

    private final BuscadorDAO buscadorDAO;
    private final ResultadosBusquedaView view;
    private final VetHeader header;
    private final HomeView homeView;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public BuscadorControllerImpl(BuscadorDAO buscadorDAO, ResultadosBusquedaView view, VetHeader header, HomeView homeView) {
        this.buscadorDAO = buscadorDAO;
        this.view = view;
        this.header = header;
        this.homeView = homeView;
        initListeners();
    }

    private void initListeners() {
        header.getSearchField().addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    ejecutarBusqueda();
                }
            }
        });
    }

    private void ejecutarBusqueda() {
        String termino = header.getSearchField().getText().trim();
        if (termino.isEmpty()) return;

        // Añadir comodines para ILIKE según instrucción
        String terminoConComodines = "%" + termino + "%";

        // Llamada al DAO
        List<Map<String, Object>> resultados = buscadorDAO.buscarGlobal(terminoConComodines);

        // Actualización de la UI en el EDT
        SwingUtilities.invokeLater(() -> {
            // OBLIGATORIAMENTE limpiar la tabla antes de insertar nuevos resultados
            DefaultTableModel model = (DefaultTableModel) view.getTable().getModel();
            model.setRowCount(0);

            for (Map<String, Object> row : resultados) {
                // Formatear fecha antes de insertar
                String fechaFormateada = "";
                Object fechaRaw = row.get("fecha_registro");
                if (fechaRaw != null) {
                    fechaFormateada = dateFormat.format(fechaRaw);
                }

                Object[] rowData = {
                        row.get("tipo_entidad"),
                        row.get("nombre_entidad"),
                        fechaFormateada,
                        row.get("modificado_por")
                };
                model.addRow(rowData);
            }

            // Cambiar a la vista de resultados
            homeView.showPanel("BUSQUEDA");
        });
    }
}
