package org.example.ui.components;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.materialdesign2.MaterialDesignA;
import org.kordamp.ikonli.materialdesign2.MaterialDesignB;
import org.kordamp.ikonli.materialdesign2.MaterialDesignM;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

/**
 * VetHeader: Cabecera premium con buscador, notificaciones y perfil.
 */
public class VetHeader extends JPanel {

    private final JLabel sectionTitle;
    private final JTextField searchField;
    private final JButton btnBuscar;
    private final JLabel userName;

    public VetHeader(String title) {
        // Columnas estrictas: título fijo, buscador expandible y centrado, usuario alineado a la derecha
        setLayout(new MigLayout("fill, insets 12 24 12 24", "[250!][grow, center][pref!]", "center"));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 232, 240))); // Slate-200

        sectionTitle = new JLabel(title);
        sectionTitle.setFont(new Font("Inter", Font.BOLD, 18));
        sectionTitle.setForeground(new Color(15, 23, 42)); // Slate-900
        add(sectionTitle, "cell 0 0, align left");

        // Search Bar (Estilo Shadcn)
        searchField = new JTextField();
        searchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar registros, mascotas...");
        searchField.setBackground(Color.decode("#f8fafc"));
        searchField.putClientProperty(FlatClientProperties.STYLE, "showClearButton: true;");
        searchField.setBorder(BorderFactory.createLineBorder(Color.decode("#e2e8f0"), 1));
        searchField.setMargin(new Insets(5, 10, 5, 10));

        btnBuscar = new JButton(FontIcon.of(MaterialDesignM.MAGNIFY, 16, Color.decode("#64748B")));
        btnBuscar.setBackground(Color.decode("#f8fafc"));
        btnBuscar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#e2e8f0"), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        add(searchField, "cell 1 0, split 2, w 300!, h 36!, align center");
        add(btnBuscar, "cell 1 0, gapleft 5, h 36!");

        // Notifications
        JButton btnNotif = createIconButton(MaterialDesignB.BELL_OUTLINE);

        // Profile Section
        JSeparator sep = new JSeparator(JSeparator.VERTICAL);
        sep.setForeground(new Color(226, 232, 240));

        userName = new JLabel("Admin");
        userName.setFont(new Font("Inter", Font.PLAIN, 14));
        userName.setForeground(new Color(51, 65, 85)); // Slate-700

        JLabel avatar = new JLabel(FontIcon.of(MaterialDesignA.ACCOUNT_CIRCLE, 32, new Color(148, 163, 184)));

        // Agrupación de elementos a la derecha alineados
        add(btnNotif, "cell 2 0, split 4, align right");
        add(sep, "height 24!, gapleft 10, gapright 10");
        add(userName);
        add(avatar, "gapleft 5");
    }

    public void setUsuarioLogueado(String nombre) {
        userName.setText(nombre);
    }

    private JButton createIconButton(org.kordamp.ikonli.Ikon iconCode) {
        JButton btn = new JButton(FontIcon.of(iconCode, 20, new Color(100, 116, 139)));
        btn.putClientProperty(FlatClientProperties.STYLE, "buttonType: borderless; hoverBackground: #f1f5f9;");
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void setTitle(String title) {
        sectionTitle.setText(title);
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getBtnBuscar() {
        return btnBuscar;
    }
}
