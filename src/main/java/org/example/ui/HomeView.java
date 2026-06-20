package org.example.ui;


import net.miginfocom.swing.MigLayout;
import org.example.ui.components.VetHeader;
import org.example.ui.components.VetMetricCard;
import org.example.ui.components.VetSidebar;
import org.kordamp.ikonli.materialdesign2.*;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * HomeView V2: Refactorizada con biblioteca de componentes VetComponents.
 * Implementa el Dashboard Premium de 3 filas estilo SaaS Moderno.
 */
public class HomeView extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    
    // Componentes V2
    private VetSidebar sidebar;
    private VetHeader header;
    
    // Botones del Sidebar (Gestionados por VetSidebar)
    private JButton btnHome;
    private JButton btnMascotas;
    private JButton btnAdoptantes;
    private JButton btnAdopciones;
    private JButton btnEmpleados;
    private JButton btnReportes;
    private JButton btnBackup;
    
    // Botones de acciones específicas
    private JButton btnGenerarReporte;

    public HomeView() {
        initWindow();
        initComponents();
    }

    private void initWindow() {
        setTitle("VetManager Pro - Dashboard");
        setSize(1280, 850);
        setMinimumSize(new Dimension(1100, 750));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(248, 250, 252)); // Slate-50
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // --- SIDEBAR V2 ---
        sidebar = new VetSidebar();
        btnHome = sidebar.addMenuItem("Dashboard", MaterialDesignH.HOME);
        btnMascotas = sidebar.addMenuItem("Mascotas", MaterialDesignC.CAT);
        btnAdoptantes = sidebar.addMenuItem("Adoptantes", MaterialDesignA.ACCOUNT_GROUP);
        btnAdopciones = sidebar.addMenuItem("Adopciones", MaterialDesignF.FILE_DOCUMENT);
        btnEmpleados = sidebar.addMenuItem("Empleados", MaterialDesignA.ACCOUNT_COG);
        btnReportes = sidebar.addMenuItem("Reportes", MaterialDesignC.CHART_BAR);
        btnBackup = sidebar.addMenuItem("Respaldo y Sistema", MaterialDesignD.DATABASE_SYNC);
        add(sidebar, BorderLayout.WEST);

        // --- MAIN AREA ---
        JPanel mainArea = new JPanel(new BorderLayout());
        mainArea.setOpaque(false);

        // HEADER V2
        header = new VetHeader("Dashboard Principal");
        mainArea.add(header, BorderLayout.NORTH);

        // CONTENT AREA (CardLayout)
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setOpaque(false);
        contentPanel.setBorder(new EmptyBorder(24, 24, 24, 24));

        // Registrar Paneles
        contentPanel.add(createDashboardPanel(), "Home");
        
        mascotasView = new MascotasView();
        contentPanel.add(mascotasView, "Mascotas");
        
        reportesView = new ReportesView();
        contentPanel.add(reportesView, "Reportes");
        
        contentPanel.add(createPlaceholderPanel("Gestión de Adoptantes", MaterialDesignA.ACCOUNT_GROUP), "Adoptantes");
        contentPanel.add(createAdopcionesPanel(), "Adopciones");
        contentPanel.add(createPlaceholderPanel("Gestión de Empleados", MaterialDesignA.ACCOUNT_COG), "Empleados");

        mainArea.add(contentPanel, BorderLayout.CENTER);
        add(mainArea, BorderLayout.CENTER);
    }

    private MascotasView mascotasView;
    public MascotasView getMascotasView() { return mascotasView; }

    private ReportesView reportesView;
    public ReportesView getReportesView() { return reportesView; }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 4, fillx, insets 0", "[fill, grow]", "[]20[]20[]"));
        panel.setOpaque(false);

        // FILA 1: MÉTRICAS (VetMetricCard)
        panel.add(new VetMetricCard("Total Mascotas", "128", MaterialDesignC.CAT, new Color(14, 165, 233)));
        panel.add(new VetMetricCard("Adopciones", "45", MaterialDesignF.FILE_CHECK, new Color(16, 185, 129)));
        panel.add(new VetMetricCard("Adoptantes", "89", MaterialDesignA.ACCOUNT_HEART, new Color(244, 63, 94)));
        panel.add(new VetMetricCard("Consultas Hoy", "12", MaterialDesignS.STETHOSCOPE, new Color(245, 158, 11)));

        // FILA 2: ACTIVIDAD Y CONSULTAS
        JPanel row2 = new JPanel(new MigLayout("fill, insets 0", "[grow 65][grow 35]", "fill"));
        row2.setOpaque(false);

        // Actividad Reciente (Card Estilo Shadcn)
        JPanel recentActivity = createStyledCard("Actividad Reciente");
        recentActivity.add(new JLabel("No hay actividad reciente para mostrar."), "center, gaptop 40");
        row2.add(recentActivity, "grow");

        // Próximas Consultas (Card Estilo Shadcn)
        JPanel upcomingConsults = createStyledCard("Próximas Consultas");
        upcomingConsults.add(new JLabel("Sin citas programadas."), "center, gaptop 40");
        row2.add(upcomingConsults, "grow");

        panel.add(row2, "span 4, growx, h 350!");

        // FILA 3: ALERTAS CRÍTICAS
        JPanel alertsPanel = new JPanel(new MigLayout("fill, insets 0", "[grow][grow][grow]", "fill"));
        alertsPanel.setOpaque(false);

        alertsPanel.add(createAlertItem("Vacunas Pendientes (5)", new Color(244, 63, 94)));
        alertsPanel.add(createAlertItem("Revisiones Post-Adopción (3)", new Color(245, 158, 11)));
        alertsPanel.add(createAlertItem("Stock Bajo: Desparasitantes", new Color(14, 165, 233)));

        panel.add(alertsPanel, "span 4, growx");

        return panel;
    }

    private JPanel createStyledCard(String title) {
        JPanel card = new JPanel(new MigLayout("wrap, fillx, insets 20", "[fill]"));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240), 1));
        
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Inter", Font.BOLD, 16));
        lblTitle.setForeground(new Color(15, 23, 42));
        card.add(lblTitle, "gapbottom 15");
        card.add(new JSeparator(), "growx, gapbottom 10");
        
        return card;
    }

    private JPanel createAlertItem(String message, Color color) {
        JPanel alert = new JPanel(new MigLayout("insets 12", "[]10[grow]"));
        alert.setBackground(Color.WHITE);
        alert.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240), 1));
        
        JLabel dot = new JLabel(FontIcon.of(MaterialDesignC.CIRCLE, 10, color));
        JLabel msg = new JLabel(message);
        msg.setFont(new Font("Inter", Font.PLAIN, 13));
        msg.setForeground(new Color(51, 65, 85));
        
        alert.add(dot);
        alert.add(msg);
        return alert;
    }

    private JPanel createPlaceholderPanel(String title, org.kordamp.ikonli.Ikon iconCode) {
        JPanel panel = new JPanel(new MigLayout("fill", "[center]", "[center]"));
        panel.setOpaque(false);
        
        FontIcon icon = FontIcon.of(iconCode, 64, new Color(203, 213, 225));
        JLabel lblIcon = new JLabel(icon);
        
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Inter", Font.BOLD, 24));
        lblTitle.setForeground(new Color(148, 163, 184));

        panel.add(lblIcon, "wrap");
        panel.add(lblTitle);
        return panel;
    }

    private JPanel createAdopcionesPanel() {
        JPanel panel = new JPanel(new MigLayout("fill", "[center]", "[center]"));
        panel.setOpaque(false);
        
        JPanel card = createStyledCard("Gestión de Adopciones");
        card.setLayout(new MigLayout("wrap, insets 40, fillx", "[fill]"));

        btnGenerarReporte = new JButton("Exportar Datos a CSV", FontIcon.of(MaterialDesignD.DOWNLOAD, 20, Color.WHITE));
        btnGenerarReporte.setBackground(Color.decode("#0ea5e9"));
        btnGenerarReporte.setForeground(Color.WHITE);
        btnGenerarReporte.setFocusPainted(false);
        btnGenerarReporte.setFont(new Font("Inter", Font.BOLD, 14));
        btnGenerarReporte.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.add(btnGenerarReporte, "h 45!, gaptop 20");
        
        panel.add(card, "width 450!");
        return panel;
    }

    public void showPanel(String name) {
        header.setTitle(getSectionTitle(name));
        cardLayout.show(contentPanel, name);
    }

    public void addContentPanel(JPanel panel, String name) {
        contentPanel.add(panel, name);
    }

    public VetHeader getHeader() {
        return header;
    }

    private String getSectionTitle(String name) {
        return switch (name) {
            case "Home" -> "Resumen General";
            case "Mascotas", "MASCOTAS" -> "Gestión de Mascotas";
            case "Adoptantes" -> "Gestión de Adoptantes";
            case "Adopciones" -> "Gestión de Adopciones";
            case "Empleados" -> "Gestión de Personal";
            case "Reportes" -> "Reportes y Métricas Avanzadas";
            case "BUSQUEDA" -> "Resultados de Búsqueda Global";
            case "BACKUP" -> "Respaldo y Seguridad de Datos";
            default -> "Sistema";
        };
    }

    public void setHomeAction(ActionListener listener) { btnHome.addActionListener(listener); }
    public void setMascotasAction(ActionListener listener) { btnMascotas.addActionListener(listener); }
    public void setAdoptantesAction(ActionListener listener) { btnAdoptantes.addActionListener(listener); }
    public void setAdopcionesAction(ActionListener listener) { btnAdopciones.addActionListener(listener); }
    public void setEmpleadosAction(ActionListener listener) { btnEmpleados.addActionListener(listener); }
    public void setReportesAction(ActionListener listener) { btnReportes.addActionListener(listener); }
    public void setBackupAction(ActionListener listener) { btnBackup.addActionListener(listener); }
    public void setGenerarReporteAction(ActionListener listener) { btnGenerarReporte.addActionListener(listener); }
    public void setLogoutAction(ActionListener listener) { sidebar.getBtnLogout().addActionListener(listener); }
}
