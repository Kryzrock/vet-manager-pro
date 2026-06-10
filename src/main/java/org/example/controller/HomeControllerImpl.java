package org.example.controller;

import org.example.DAO.h2.BuscadorDAOH2Impl;
import org.example.DAO.h2.EmpleadoEncargadoDAOH2Impl;
import org.example.DAO.h2.MascotaDAOH2impl;
import org.example.DAO.h2.ReportesDAOH2Impl;
import org.example.DAO.interfaces.BuscadorDAO;
import org.example.DAO.interfaces.EmpleadoEncargadoDAO;
import org.example.DAO.interfaces.MascotaDAO;
import org.example.DAO.interfaces.ReportesDAO;
import org.example.controller.interfaces.HomeController;
import org.example.models.Adopcion;
import org.example.service.interfaces.AdopcionService;
import org.example.ui.HomeView;
import org.example.ui.LoginView;
import org.example.ui.ResultadosBusquedaView;

import javax.swing.*;

import java.io.File;

public class HomeControllerImpl implements HomeController {
    private HomeView view;
    private AdopcionService adopcionService;
    private MascotasControllerImpl mascotasController;
    private ReportesControllerImpl reportesController;
    private BuscadorControllerImpl buscadorController;

    public HomeControllerImpl(HomeView view, AdopcionService adopcionService) {
        this.view = view;
        this.adopcionService = adopcionService;
        
        // Inicializar controlador de Mascotas
        MascotaDAO mascotaDAO = new MascotaDAOH2impl();
        this.mascotasController = new MascotasControllerImpl(view.getMascotasView(), mascotaDAO);

        // Inicializar controlador de Reportes
        ReportesDAO reportesDAO = new ReportesDAOH2Impl();
        this.reportesController = new ReportesControllerImpl(view.getReportesView(), reportesDAO);

        // Inicializar controlador de Búsqueda Global
        BuscadorDAO buscadorDAO = new BuscadorDAOH2Impl();
        ResultadosBusquedaView busquedaView = new ResultadosBusquedaView();
        this.view.addContentPanel(busquedaView, "BUSQUEDA");
        this.buscadorController = new BuscadorControllerImpl(buscadorDAO, busquedaView, view.getHeader(), view);

        // Configurar navegación
        this.view.setHomeAction(e -> this.view.showPanel("Home"));
        this.view.setMascotasAction(e -> {
            this.view.showPanel("Mascotas");
            this.mascotasController.cargarTabla();
        });
        this.view.setAdoptantesAction(e -> this.view.showPanel("Adoptantes"));
        this.view.setAdopcionesAction(e -> this.view.showPanel("Adopciones"));
        this.view.setEmpleadosAction(e -> this.view.showPanel("Empleados"));
        this.view.setReportesAction(e -> {
            this.view.showPanel("Reportes");
            this.reportesController.cargarMetricasIniciales();
        });

        // Configurar acciones de botones
        this.view.setGenerarReporteAction(e -> generarReporte());
        this.view.setLogoutAction(e -> cerrarSesion());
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
}
