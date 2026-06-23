package org.example.ui;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;
import net.miginfocom.swing.MigLayout;
import org.example.ui.components.VetDataTable;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * ReportesView: Dashboard de métricas avanzadas.
 * Implementa estética Shadcn UI con paneles independientes (Cards).
 */
public class ReportesView extends JPanel {

    private DatePicker dateDesde;
    private DatePicker dateHasta;
    private JButton btnFiltrar;
    private JButton btnLimpiar;

    private VetDataTable tableTopMascotas;
    private VetDataTable tableTopEmpleados;
    private VetDataTable tablePorEspecie;

    public ReportesView() {
        initComponents();
    }

    private void initComponents() {
        setLayout(new MigLayout("fillx, insets 20", "[grow]", "[]20[]"));
        setBackground(Color.decode("#F8FAFC"));

        // 1. Panel Superior: Filtros
        JPanel panelFiltros = createCardPanel();
        panelFiltros.setLayout(new MigLayout("insets 10, fillx", "[][150!][][150!][push][]", "[]10[]"));
        
        JLabel lblTitulo = new JLabel("Reportes de Adopción");
        lblTitulo.setFont(new Font("Inter", Font.BOLD, 18));
        lblTitulo.setForeground(Color.decode("#0F172A"));

        DatePickerSettings settingsDesde = new DatePickerSettings();
        settingsDesde.setAllowEmptyDates(false);
        dateDesde = new DatePicker(settingsDesde);

        DatePickerSettings settingsHasta = new DatePickerSettings();
        settingsHasta.setAllowEmptyDates(false);
        dateHasta = new DatePicker(settingsHasta);

        btnFiltrar = new JButton("Filtrar Resultados");
        btnFiltrar.setBackground(Color.decode("#0EA5E9"));
        btnFiltrar.setForeground(Color.WHITE);
        btnFiltrar.setFocusPainted(false);
        btnFiltrar.setFont(new Font("Inter", Font.BOLD, 13));

        btnLimpiar = new JButton("Limpiar Filtros");
        btnLimpiar.setBackground(Color.decode("#F1F5F9"));
        btnLimpiar.setForeground(Color.decode("#475569"));
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setFont(new Font("Inter", Font.BOLD, 13));

        JPanel panelBotones = new JPanel(new MigLayout("insets 0, gap 10", "[][]"));
        panelBotones.setOpaque(false);
        panelBotones.add(btnFiltrar, "h 35!");
        panelBotones.add(btnLimpiar, "h 35!");

        panelFiltros.add(lblTitulo, "span, wrap");
        panelFiltros.add(new JLabel("Desde:"));
        panelFiltros.add(dateDesde, "growx");
        panelFiltros.add(new JLabel("Hasta:"));
        panelFiltros.add(dateHasta, "growx");
        panelFiltros.add(new JLabel(""), "growx");
        panelFiltros.add(panelBotones, "align right");

        add(panelFiltros, "wrap, growx");

        // 2. Cuerpo Central: Tarjetas de Métricas (Grilla)
        JPanel panelGrilla = new JPanel(new MigLayout("fill, insets 0", "[grow]20[grow]20[grow]", "[grow]"));
        panelGrilla.setOpaque(false);

        // Card 1: Top Mascotas
        tableTopMascotas = new VetDataTable();
        tableTopMascotas.setModel(new DefaultTableModel(new String[]{"Mascota", "Total Adopciones"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        panelGrilla.add(createReportCard("Top 3 Mascotas", tableTopMascotas), "grow");

        // Card 2: Top Empleados
        tableTopEmpleados = new VetDataTable();
        tableTopEmpleados.setModel(new DefaultTableModel(new String[]{"Empleado", "Total Adopciones"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        panelGrilla.add(createReportCard("Top Empleados", tableTopEmpleados), "grow");

        // Card 3: Por Especie
        tablePorEspecie = new VetDataTable();
        tablePorEspecie.setModel(new DefaultTableModel(new String[]{"Especie", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        panelGrilla.add(createReportCard("Adopciones por Especie", tablePorEspecie), "grow");

        add(panelGrilla, "growx");
    }

    private JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        // Uso de BorderFactory nativo para diseño Shadcn
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1),
                new EmptyBorder(10, 10, 10, 10)
        ));
        return panel;
    }

    private JPanel createReportCard(String title, VetDataTable table) {
        JPanel card = createCardPanel();
        card.setLayout(new BorderLayout(0, 15));

        JLabel lblHeader = new JLabel(title);
        lblHeader.setFont(new Font("Inter", Font.BOLD, 15));
        lblHeader.setForeground(Color.decode("#64748B"));
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);

        card.add(lblHeader, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);

        return card;
    }

    // Getters para el controlador
    public DatePicker getDateDesde() { return dateDesde; }
    public DatePicker getDateHasta() { return dateHasta; }
    public JButton getBtnFiltrar() { return btnFiltrar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public VetDataTable getTableTopMascotas() { return tableTopMascotas; }
    public VetDataTable getTableTopEmpleados() { return tableTopEmpleados; }
    public VetDataTable getTablePorEspecie() { return tablePorEspecie; }
}
