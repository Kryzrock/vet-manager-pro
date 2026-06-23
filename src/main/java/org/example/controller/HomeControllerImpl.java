package org.example.controller;

import org.example.DAO.h2.BackupDAOH2Impl;
import org.example.DAO.h2.BuscadorDAOH2Impl;
import org.example.DAO.h2.EmpleadoEncargadoDAOH2Impl;
import org.example.DAO.h2.MascotaDAOH2impl;
import org.example.DAO.h2.ReportesDAOH2Impl;
import org.example.DAO.interfaces.BackupDAO;
import org.example.DAO.interfaces.BuscadorDAO;
import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.DAO.interfaces.MascotaDAO;
import org.example.DAO.interfaces.ReportesDAO;
import org.example.controller.interfaces.HomeController;
import org.example.models.Adopcion;
import org.example.service.interfaces.AdopcionService;
import org.example.ui.BackupView;
import org.example.ui.HomeView;
import org.example.ui.LoginView;
import org.example.ui.MascotasMasterDetailView;
import org.example.ui.ResultadosBusquedaView;
import org.example.DAO.interfaces.AdoptanteDAO;
import org.example.DAO.h2.AdoptanteDAOH2Impl;
import org.example.DAO.interfaces.AdopcionDAO;
import org.example.DAO.h2.AdopcionDAOH2Impl;

import javax.swing.*;

import java.io.File;

public class HomeControllerImpl implements HomeController {
    private HomeView view;
    private AdopcionService adopcionService;
    private ReportesControllerImpl reportesController;
    private MascotasMasterDetailControllerImpl mascotasController;
    
    private final MascotaDAO mascotaDAO;
    private final AdopcionDAO adopcionDAO;
    private final EmpleadoEncargadoDAO empleadoDAO;

    public HomeControllerImpl(HomeView view, AdopcionService adopcionService) {
        this.view = view;
        this.adopcionService = adopcionService;

        // Inicializar DAOs
        this.mascotaDAO = new MascotaDAOH2impl();
        AdoptanteDAO adoptanteDAO = new AdoptanteDAOH2Impl();
        this.empleadoDAO = new EmpleadoEncargadoDAOH2Impl();
        this.adopcionDAO = new AdopcionDAOH2Impl(adoptanteDAO, this.empleadoDAO, this.mascotaDAO);
        
        // Registrar nueva vista Master-Detail en el CardLayout
        MascotasMasterDetailView masterDetailView = new MascotasMasterDetailView();
        this.view.addContentPanel(masterDetailView, "MASCOTAS");

        // Inicializar controlador de Mascotas Master-Detail
        this.mascotasController = new MascotasMasterDetailControllerImpl(this.mascotaDAO, this.adopcionDAO, masterDetailView);

        // Inicializar controlador de Reportes
        ReportesDAO reportesDAO = new ReportesDAOH2Impl();
        this.reportesController = new ReportesControllerImpl(view.getReportesView(), reportesDAO);

        // Inicializar controlador de Búsqueda Global
        BuscadorDAO buscadorDAO = new BuscadorDAOH2Impl();
        ResultadosBusquedaView busquedaView = new ResultadosBusquedaView();
        this.view.addContentPanel(busquedaView, "BUSQUEDA");
        new BuscadorControllerImpl(buscadorDAO, busquedaView, view.getHeader(), view, this);

        // Inicializar controlador de Backup y Sistema
        BackupDAO backupDAO = new BackupDAOH2Impl();
        BackupView backupView = new BackupView();
        this.view.addContentPanel(backupView, "BACKUP");
        new BackupControllerImpl(backupDAO, backupView);

        // Configurar navegación
        this.view.setHomeAction(e -> {
            this.view.showPanel("Home");
            actualizarMetricasDashboard();
        });
        this.view.setMascotasAction(e -> {
            this.view.showPanel("MASCOTAS");
        });
        this.view.setAdoptantesAction(e -> this.view.showPanel("Adoptantes"));
        this.view.setAdopcionesAction(e -> this.view.showPanel("Adopciones"));
        this.view.setEmpleadosAction(e -> this.view.showPanel("Empleados"));
        this.view.setReportesAction(e -> {
            this.view.showPanel("Reportes");
            this.reportesController.resetearVista();
            this.reportesController.cargarMetricasIniciales();
        });
        this.view.setBackupAction(e -> this.view.showPanel("BACKUP"));

        // Configurar acciones de botones
        this.view.setGenerarReporteAction(e -> generarReporte());
        this.view.setLogoutAction(e -> cerrarSesion());

        // Cargar métricas iniciales
        actualizarMetricasDashboard();
    }

    private void cerrarSesion() {
        view.dispose();
        LoginView loginView = new LoginView();
        EmpleadoEncargadoDAO empleadoDAO = new EmpleadoEncargadoDAOH2Impl();
        new LoginControllerImpl(loginView, empleadoDAO);
        loginView.setVisible(true);
    }

    private void generarReporte() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Reporte de Adopciones");
        fileChooser.setSelectedFile(new File("reporte_adopciones.csv"));

        int userSelection = fileChooser.showSaveDialog(view);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try {
                adopcionService.exportarReporteAdopciones(fileToSave);
                JOptionPane.showMessageDialog(view, "Reporte exportado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(view, "Error al exportar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void registrarNuevaAdopcion(Adopcion adopcion) {
        try {
            adopcionService.registrarAdopcion(adopcion);
            JOptionPane.showMessageDialog(view, "Adopción registrada con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage(), "Error de Validación", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void abrirAdopcion() {

    }

    @Override
    public void cerrarAdopcion() {

    }

    @Override
    public void mostrarMascotaEspecifica(String nombreMascota) {
        this.view.showPanel("MASCOTAS");
        if (this.mascotasController != null) {
            this.mascotasController.seleccionarMascotaPorNombre(nombreMascota);
        }
    }

    private void actualizarMetricasDashboard() {
        SwingUtilities.invokeLater(() -> {
            try {
                int totalMascotas = mascotaDAO.count();
                int totalAdopciones = adopcionDAO.count();
                int totalEmpleados = empleadoDAO.count();

                view.setTotalMascotas(totalMascotas);
                view.setTotalAdopciones(totalAdopciones);
                view.setTotalEmpleados(totalEmpleados);
            } catch (Exception e) {
                System.err.println("Error al actualizar métricas del dashboard: " + e.getMessage());
            }
        });
    }
}
