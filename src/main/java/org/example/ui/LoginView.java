package org.example.ui;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.materialdesign2.MaterialDesignA;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
/*import javax.swing.border.EmptyBorder; */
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
    private JLabel lblIlustracion;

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
        // Layout principal dividido en dos columnas exactas
        setLayout(new MigLayout("fill, insets 0", "[50%, fill][50%, fill]", "[fill]"));

        // COLUMNA IZQUIERDA (Formulario)
        JPanel leftPanel = new JPanel(new MigLayout("fill, insets 0", "[center]", "[center]"));
        leftPanel.setBackground(Color.WHITE);

        // Contenedor del Formulario
        JPanel formContainer = new JPanel(new MigLayout("wrap, fillx, insets 20 40 20 40", "[fill]"));
        formContainer.setBackground(Color.WHITE);

        // TÍTULO Y SUBTÍTULO
        JLabel title = new JLabel("Bienvenido de nuevo");
        title.setFont(new Font("Inter", Font.BOLD, 26));
        title.setForeground(Color.decode("#0F172A"));
        
        JLabel subtitle = new JLabel("Ingresa a la plataforma para gestionar tu veterinaria");
        subtitle.setFont(new Font("Inter", Font.PLAIN, 14));
        subtitle.setForeground(Color.decode("#64748B"));

        // ICONO DE LOGO (Simulado con Ikonli)
        FontIcon logoIcon = FontIcon.of(MaterialDesignA.ACCOUNT_CIRCLE_OUTLINE, 48, Color.decode("#0EA5E9"));
        JLabel logoLabel = new JLabel(logoIcon);

        formContainer.add(logoLabel, "center, gapbottom 10");
        formContainer.add(title, "center, gapbottom 5");
        formContainer.add(subtitle, "center, gapbottom 30");

        // CAMPOS DE ENTRADA
        formContainer.add(new JLabel("Email o Usuario"), "gapbottom 5");
        username = new JTextField();
        username.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "ejemplo@veterinaria.com");
        formContainer.add(username, "h 40!, gapbottom 15");

        formContainer.add(new JLabel("Contraseña"), "gapbottom 5");
        password = new JPasswordField();
        password.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "••••••••");
        password.putClientProperty(FlatClientProperties.STYLE, "showRevealButton: true;");
        formContainer.add(password, "h 40!, gapbottom 25");

        // BOTÓN LOGIN (Acción Principal)
        login = new JButton("Iniciar Sesión");
        login.setBackground(Color.decode("#0EA5E9"));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setFont(new Font("Inter", Font.BOLD, 14));
        login.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        formContainer.add(login, "h 45!, gapbottom 20");

        // SEPARADOR / OTRAS ACCIONES
        JSeparator separator = new JSeparator();
        formContainer.add(separator, "gapbottom 20");

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        footerPanel.setOpaque(false);
        JLabel noCuenta = new JLabel("¿No tienes cuenta?");
        noCuenta.setForeground(Color.decode("#64748B"));
        
        register = new JButton("Regístrate");
        register.setForeground(Color.decode("#0EA5E9"));
        register.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        register.setContentAreaFilled(false);
        register.setFocusPainted(false);
        register.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        footerPanel.add(noCuenta);
        footerPanel.add(register);
        formContainer.add(footerPanel);

        leftPanel.add(formContainer, "width 320::400");
        add(leftPanel, "cell 0 0, grow");

        // COLUMNA DERECHA (Hero Panel)
        JPanel rightPanel = new JPanel(new MigLayout("wrap, fill, insets 40", "[center]", "[center]"));
        rightPanel.setBackground(Color.decode("#A5C1B0"));

        lblIlustracion = new JLabel();

        JLabel heroTitle = new JLabel("<html><center>Transformando la<br>gestión veterinaria</center></html>");
        heroTitle.setFont(new Font("Inter", Font.BOLD, 28));
        heroTitle.setForeground(Color.decode("#333333"));
        
        JLabel heroSubtitle = new JLabel("<html><center>La plataforma SaaS líder para el cuidado de tus pacientes.<br>Accede a herramientas de diagnóstico, historial clínico y más.</center></html>");
        heroSubtitle.setFont(new Font("Inter", Font.PLAIN, 14));
        heroSubtitle.setForeground(Color.decode("#333333"));

        rightPanel.add(lblIlustracion, "gapbottom 20");
        rightPanel.add(heroTitle, "gapbottom 15");
        rightPanel.add(heroSubtitle, "");

        add(rightPanel, "cell 1 0, grow");
    }

    public JLabel getLblIlustracion() { return lblIlustracion; }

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
