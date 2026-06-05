package org.example;

import org.example.controller.LoginControllerImpl;
import org.example.controller.interfaces.LoginController;
import org.example.ui.LoginView;

public class Main {
    public static void main(String[] args) {
        LoginView loginView = new LoginView();
        loginView.setVisible(true);
    }
}