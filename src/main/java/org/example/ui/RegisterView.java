package org.example.ui;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RegisterView extends JDialog {
    private JTextField txtnombre;
    private JTextField username;
    private JTextField dni;
    private JPasswordField password;
    private JButton btnRegistrar;

    public RegisterView(JFrame parent) {
        super(parent, "Registro de Empleado", true);
        setLocationRelativeTo(parent);
        setResizable(false);

        // Panel principal con fondo blanco y MigLayout limpio
        JPanel contentPanel = new JPanel(new MigLayout("wrap, fill, insets 30 40 30 40", "[fill]"));
        contentPanel.setBackground(Color.WHITE);
        setContentPane(contentPanel);

        // TÍTULO Y SUBTÍTULO
        JLabel titleLabel = new JLabel("Crear Cuenta");
        titleLabel.setFont(new Font("Inter", Font.BOLD, 24));
        titleLabel.setForeground(Color.decode("#0F172A"));
        contentPanel.add(titleLabel, "gapbottom 5");

        JLabel subtitleLabel = new JLabel("Registra un nuevo empleado en el sistema");
        subtitleLabel.setFont(new Font("Inter", Font.PLAIN, 13));
        subtitleLabel.setForeground(Color.decode("#64748B"));
        contentPanel.add(subtitleLabel, "gapbottom 20");

        // CAMPOS DE ENTRADA MODERNOS CON PLACEHOLDERS
        contentPanel.add(new JLabel("Nombre Completo"), "gapbottom 5");
        txtnombre = new JTextField();
        txtnombre.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Ej. Juan Pérez");
        contentPanel.add(txtnombre, "h 40!, gapbottom 15");

        contentPanel.add(new JLabel("Usuario"), "gapbottom 5");
        username = new JTextField();
        username.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Ej. juan.perez");
        contentPanel.add(username, "h 40!, gapbottom 15");

        contentPanel.add(new JLabel("DNI"), "gapbottom 5");
        dni = new JTextField();
        dni.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Ej. 12345678");
        contentPanel.add(dni, "h 40!, gapbottom 15");

        contentPanel.add(new JLabel("Contraseña"), "gapbottom 5");
        password = new JPasswordField();
        password.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "••••••••");
        password.putClientProperty(FlatClientProperties.STYLE, "showRevealButton: true;");
        contentPanel.add(password, "h 40!, gapbottom 25");

        // BOTÓN REGISTRAR CELESTE
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBackground(Color.decode("#0EA5E9"));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setFont(new Font("Inter", Font.BOLD, 14));
        btnRegistrar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        contentPanel.add(btnRegistrar, "h 45!, span, growx");

        // --- LA MAGIA ACÁ ---
        this.pack(); // Calcula el tamaño exacto para que todo entre perfecto
        setLocationRelativeTo(parent); // Lo volvemos a centrar ahora que tiene el tamaño real
    }

    public String getNombre(){ return txtnombre.getText(); }
    public String getUsername(){ return username.getText(); }
    public String getPassword(){ return new String(password.getPassword()); }
    public int getDni(){ 
        String dniText = dni.getText().trim();
        if (dniText.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(dniText);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public JButton getBtnRegistrar() { return btnRegistrar; }

    public void setRegistrarAction(ActionListener listener){btnRegistrar.addActionListener(listener);}

    public void cerrar(){dispose();}
}
