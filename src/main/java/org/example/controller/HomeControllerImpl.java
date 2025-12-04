package org.example.controller;

import org.example.controller.interfaces.HomeController;
import org.example.ui.HomeView;

public class HomeControllerImpl implements HomeController {
    private HomeView view;

    public HomeControllerImpl(HomeView view) {
        this.view = view;

      /*  view.setRegistrarAdopcionAction(e -> abrirAdopcion());
        view.setSalirAction(e -> cerrarAdopcion());*/
    }

    @Override
    public void abrirAdopcion() {

    }

    @Override
    public void cerrarAdopcion() {

    }
}
