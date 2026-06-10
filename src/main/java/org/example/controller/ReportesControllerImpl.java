package org.example.controller;

import org.example.DAO.interfaces.ReportesDAO;
import org.example.ui.ReportesView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * ReportesControllerImpl: Orquestador para la lógica de visualización de métricas avanzadas.
 */
public class ReportesControllerImpl {

    private final ReportesView view;
    private final ReportesDAO reportesDAO;

    public ReportesControllerImpl(ReportesView view, ReportesDAO reportesDAO) {
        this.view = view;
        this.reportesDAO = reportesDAO;
        initController();
    }

    private void initController() {
        view.getBtnFiltrar().addActionListener(e -> filtrarPorFecha());
    }

    public void cargarMetricasIniciales() {
        SwingUtilities.invokeLater(() -> {
            poblarTabla(view.getTableTopMascotas(), reportesDAO.obtenerTop3MascotasAdoptadas());
            poblarTabla(view.getTableTopEmpleados(), reportesDAO.obtenerTopEmpleadosAdopciones());
            poblarTabla(view.getTablePorEspecie(), reportesDAO.obtenerAdopcionesPorEspecie());
        });
    }

    private void poblarTabla(JTable tabla, List<Map<String, Object>> datos) {
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);

        for (Map<String, Object> fila : datos) {
            Object[] rowData = new Object[model.getColumnCount()];
            for (int i = 0; i < model.getColumnCount(); i++) {
                String columnName = model.getColumnName(i);
                // Mapeo flexible basado en etiquetas SQL de ReportesDAOH2Impl
                rowData[i] = fila.getOrDefault(columnName, "");
            }
            model.addRow(rowData);
        }
    }

    private void filtrarPorFecha() {
        LocalDate inicio = view.getDateDesde().getDate();
        LocalDate fin = view.getDateHasta().getDate();

        if (inicio == null || fin == null) {
            // En una versión futura podríamos usar un JLabel de error inline en ReportesView
            System.err.println("Fechas inválidas para filtrado.");
            return;
        }

        List<Map<String, Object>> resultados = reportesDAO.obtenerAdopcionesPorRangoFecha(inicio, fin);
        System.out.println("Registros encontrados en el rango [" + inicio + " - " + fin + "]: " + resultados.size());
        
        // Volcado opcional a consola para auditoría técnica
        resultados.forEach(System.out::println);
    }
}
