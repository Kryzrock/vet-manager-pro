package org.example.controller;

import org.example.controller.interfaces.HomeController;
import org.example.models.Adopcion;
import org.example.service.interfaces.AdopcionService;
import org.example.ui.HomeView;

import javax.swing.*;

public class HomeControllerImpl implements HomeController {
    private HomeView view;
    private AdopcionService adopcionService;

    public HomeControllerImpl(HomeView view, AdopcionService adopcionService) {
        this.view = view;
        this.adopcionService = adopcionService;

      /*  view.setRegistrarAdopcionAction(e -> abrirAdopcion());
        view.setSalirAction(e -> cerrarAdopcion());*/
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
