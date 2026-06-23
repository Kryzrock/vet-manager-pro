package org.example.ui.components;

import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.materialdesign2.MaterialDesignC;
import org.kordamp.ikonli.materialdesign2.MaterialDesignD;
import org.kordamp.ikonli.materialdesign2.MaterialDesignP;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * VetActionToolbar: Barra de herramientas superior para el módulo de Gestión de Mascotas.
 * Sigue la estética premium Shadcn UI con botones estilizados de forma nativa.
 */
public class VetActionToolbar extends JPanel {

    private final JButton btnNuevaMascota;

    public VetActionToolbar() {
        setLayout(new MigLayout("fillx, insets 0 0 12 0", "[grow][]", "center"));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#E2E8F0"))); // Borde inferior Slate-200

        // Título de la sección (H1 Page Title - 24px Bold)
        JLabel lblTitle = new JLabel("Gestión de Mascotas");
        lblTitle.setFont(new Font("Inter", Font.BOLD, 24));
        lblTitle.setForeground(Color.decode("#0F172A")); // Slate-900

        // Botón Nueva Mascota (Estilo Primario: Sky Blue / #0EA5E9)
        btnNuevaMascota = new JButton("Nueva Mascota", FontIcon.of(MaterialDesignP.PLUS, 16, Color.WHITE));
        btnNuevaMascota.setBackground(Color.decode("#0EA5E9"));
        btnNuevaMascota.setForeground(Color.WHITE);
        btnNuevaMascota.setFont(new Font("Inter", Font.BOLD, 13));
        btnNuevaMascota.setFocusPainted(false);
        btnNuevaMascota.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnNuevaMascota.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#0EA5E9"), 1),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));

        add(lblTitle, "left");
        add(btnNuevaMascota);
    }

    // Métodos para asignar ActionListeners
    public void setNuevaMascotaAction(ActionListener listener) {
        btnNuevaMascota.addActionListener(listener);
    }

    // Getters de los botones si son necesarios
    public JButton getBtnNuevaMascota() { return btnNuevaMascota; }
}
