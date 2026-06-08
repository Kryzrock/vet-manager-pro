package org.example.ui;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.materialdesign2.MaterialDesignA;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * LoginView refactorizada siguiendo estándares SaaS 2026.
 * Implementa una "Centered Card" con MigLayout y FlatLaf.
 */
public class LoginView extends JFrame {

    private JTextField username;
    private JPasswordField password;
    private JButton login;
    private JButton register;

    public LoginView() {
        initWindow();
        initComponents();
    }

    private void initWindow() {
        setTitle("Veterinaria SaaS - Acceso");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600); // Ventana más grande para que la card "respire"
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Color de fondo de la ventana (Surface Background)
        getContentPane().setBackground(new Color(249, 250, 251));
    }

    private void initComponents() {
        // Layout principal centrado
        setLayout(new MigLayout("fill, insets 0", "[center]", "[center]"));

        // CARD PRINCIPAL
        JPanel card = new JPanel(new MigLayout("wrap, fillx, insets 40 50 40 50", "[fill]"));
        card.setBackground(Color.WHITE);
        
        // Efecto de bordes redondeados y sombra (vía propiedades de FlatLaf)
        card.putClientProperty(FlatClientProperties.STYLE, "" +
                "arc: 20;" +
                "background: #FFFFFF;");
        
        // TÍTULO Y SUBTÍTULO
        JLabel title = new JLabel("Bienvenido de nuevo");
        title.setFont(new Font("Inter", Font.BOLD, 26));
        title.setForeground(new Color(17, 24, 39));
        
        JLabel subtitle = new JLabel("Ingresa a la plataforma para gestionar tu veterinaria");
        subtitle.setFont(new Font("Inter", Font.PLAIN, 14));
        subtitle.setForeground(new Color(107, 114, 128));

        // ICONO DE LOGO (Simulado con Ikonli)
        FontIcon logoIcon = FontIcon.of(MaterialDesignA.ACCOUNT_CIRCLE_OUTLINE, 48, new Color(0, 122, 255));
        JLabel logoLabel = new JLabel(logoIcon);

        card.add(logoLabel, "center, gapbottom 10");
        card.add(title, "center, gapbottom 5");
        card.add(subtitle, "center, gapbottom 30");

        // CAMPOS DE ENTRADA
        card.add(new JLabel("Email o Usuario"), "gapbottom 5");
        username = new JTextField();
        username.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "ejemplo@veterinaria.com");
        username.putClientProperty(FlatClientProperties.STYLE, "arc: 10;");
        card.add(username, "h 40!, gapbottom 15");

        card.add(new JLabel("Contraseña"), "gapbottom 5");
        password = new JPasswordField();
        password.putClientProperty(FlatClientProperties.STYLE, "arc: 10; showRevealButton: true;");
        card.add(password, "h 40!, gapbottom 25");

        // BOTÓN LOGIN (Acción Principal)
        login = new JButton("Iniciar Sesión");
        login.putClientProperty(FlatClientProperties.STYLE, "" +
                "background: #007AFF;" +
                "foreground: #FFFFFF;" +
                "arc: 10;" +
                "borderWidth: 0;" +
                "focusWidth: 0;");
        login.setFont(new Font("Inter", Font.BOLD, 14));
        login.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.add(login, "h 45!, gapbottom 20");

        // SEPARADOR / OTRAS ACCIONES
        JSeparator separator = new JSeparator();
        card.add(separator, "gapbottom 20");

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        footerPanel.setOpaque(false);
        JLabel noCuenta = new JLabel("¿No tienes cuenta?");
        noCuenta.setForeground(new Color(107, 114, 128));
        
        register = new JButton("Regístrate");
        register.putClientProperty(FlatClientProperties.STYLE, "buttonType: help; foreground: #007AFF;");
        register.setBorder(new EmptyBorder(0,0,0,0));
        register.setContentAreaFilled(false);
        register.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        footerPanel.add(noCuenta);
        footerPanel.add(register);
        card.add(footerPanel);

        // Añadir la card al centro del JFrame
        add(card, "width 400::450");
    }

    public String getUsername() { return username.getText(); }
    public String getPassword() { return new String(password.getPassword()); }

    public void cerrar() {
        dispose();
    }

    public void setLoginAction(ActionListener listener) {
        login.addActionListener(listener);
    }

    public void setRegistroAction(ActionListener listener) {
        register.addActionListener(listener);
    }
}
