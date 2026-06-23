package org.example.controller;

import org.example.DAO.interfaces.ReportesDAO;
import org.example.ui.ReportesView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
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
        view.getBtnLimpiar().addActionListener(e -> resetearVista());
    }

    public void resetearVista() {
        SwingUtilities.invokeLater(() -> {
            view.getDateDesde().setDate(null);
            view.getDateHasta().setDate(null);
            ((DefaultTableModel) view.getTableTopMascotas().getModel()).setRowCount(0);
            ((DefaultTableModel) view.getTableTopEmpleados().getModel()).setRowCount(0);
            ((DefaultTableModel) view.getTablePorEspecie().getModel()).setRowCount(0);
        });
    }

    public void cargarMetricasIniciales() {
        SwingUtilities.invokeLater(() -> {
            poblarTabla(view.getTableTopMascotas(), reportesDAO.obtenerTop3MascotasAdoptadas());
            poblarTabla(view.getTableTopEmpleados(), reportesDAO.obtenerTopEmpleadosAdopciones());
            poblarTabla(view.getTablePorEspecie(), reportesDAO.obtenerAdopcionesPorEspecie());
        });
    }

    private Object getCaseInsensitiveValue(Map<String, Object> map, String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        String upperKey = key.toUpperCase();
        if (map.containsKey(upperKey)) {
            return map.get(upperKey);
        }
        String lowerKey = key.toLowerCase();
        if (map.containsKey(lowerKey)) {
            return map.get(lowerKey);
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(key)) {
                return entry.getValue();
            }
        }
        return null;
    }

    private void poblarTabla(JTable tabla, List<Map<String, Object>> datos) {
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);

        for (Map<String, Object> fila : datos) {
            Object[] rowData = new Object[model.getColumnCount()];
            for (int i = 0; i < model.getColumnCount(); i++) {
                String columnName = model.getColumnName(i);
                // Mapeo flexible basado en etiquetas SQL de ReportesDAOH2Impl
                String key = columnName.equals("Total Adopciones") ? "Total" : columnName;
                Object value = getCaseInsensitiveValue(fila, key);
                rowData[i] = value != null ? value : "";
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

        // Actualización visual obligatoria dentro del EDT
        SwingUtilities.invokeLater(() -> {
            DefaultTableModel modelMascotas = (DefaultTableModel) view.getTableTopMascotas().getModel();
            DefaultTableModel modelEmpleados = (DefaultTableModel) view.getTableTopEmpleados().getModel();
            DefaultTableModel modelEspecie = (DefaultTableModel) view.getTablePorEspecie().getModel();

            modelMascotas.setRowCount(0);
            modelEmpleados.setRowCount(0);
            modelEspecie.setRowCount(0);

            // 1. Calcular y poblar Top Mascotas (limite a 3)
            Map<String, Integer> mascotaMap = new HashMap<>();
            for (Map<String, Object> r : resultados) {
                Object val = getCaseInsensitiveValue(r, "Mascota");
                if (val != null) {
                    String name = val.toString();
                    mascotaMap.put(name, mascotaMap.getOrDefault(name, 0) + 1);
                }
            }
            List<Map.Entry<String, Integer>> listMascotas = new ArrayList<>(mascotaMap.entrySet());
            listMascotas.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
            int countMascotas = 0;
            for (Map.Entry<String, Integer> entry : listMascotas) {
                if (countMascotas >= 3) break;
                modelMascotas.addRow(new Object[]{entry.getKey(), entry.getValue()});
                countMascotas++;
            }

            // 2. Calcular y poblar Top Empleados
            Map<String, Integer> empleadoMap = new HashMap<>();
            for (Map<String, Object> r : resultados) {
                Object val = getCaseInsensitiveValue(r, "Empleado");
                if (val != null) {
                    String name = val.toString();
                    empleadoMap.put(name, empleadoMap.getOrDefault(name, 0) + 1);
                }
            }
            List<Map.Entry<String, Integer>> listEmpleados = new ArrayList<>(empleadoMap.entrySet());
            listEmpleados.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
            for (Map.Entry<String, Integer> entry : listEmpleados) {
                modelEmpleados.addRow(new Object[]{entry.getKey(), entry.getValue()});
            }

            // 3. Calcular y poblar Adopciones por Especie
            Map<String, Integer> especieMap = new HashMap<>();
            for (Map<String, Object> r : resultados) {
                Object val = getCaseInsensitiveValue(r, "Especie");
                if (val != null) {
                    String name = val.toString();
                    especieMap.put(name, especieMap.getOrDefault(name, 0) + 1);
                }
            }
            List<Map.Entry<String, Integer>> listEspecie = new ArrayList<>(especieMap.entrySet());
            listEspecie.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
            for (Map.Entry<String, Integer> entry : listEspecie) {
                modelEspecie.addRow(new Object[]{entry.getKey(), entry.getValue()});
            }
        });
    }
}
