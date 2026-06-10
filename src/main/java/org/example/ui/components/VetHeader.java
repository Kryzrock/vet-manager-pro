package org.example.ui.components;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.materialdesign2.MaterialDesignA;
import org.kordamp.ikonli.materialdesign2.MaterialDesignB;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

/**
 * VetHeader: Cabecera premium con buscador, notificaciones y perfil.
 */
public class VetHeader extends JPanel {

    private final JLabel sectionTitle;
    private final JTextField searchField;

    public VetHeader(String title) {
        setLayout(new MigLayout("fill, insets 12 24 12 24", "[][push][][][]", "center"));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 232, 240))); // Slate-200

        sectionTitle = new JLabel(title);
        sectionTitle.setFont(new Font("Inter", Font.BOLD, 18));
        sectionTitle.setForeground(new Color(15, 23, 42)); // Slate-900
        add(sectionTitle);

        // Search Bar (Estilo Shadcn)
        searchField = new JTextField();
        searchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar registros, mascotas...");
        searchField.setBackground(Color.decode("#f8fafc"));
        searchField.putClientProperty(FlatClientProperties.STYLE, "showClearButton: true;");
        searchField.setBorder(BorderFactory.createLineBorder(Color.decode("#e2e8f0"), 1));
        searchField.setMargin(new Insets(5, 10, 5, 10));
        add(searchField, "width 320!, gapleft 40");

        // Notifications
        JButton btnNotif = createIconButton(MaterialDesignB.BELL_OUTLINE);
        add(btnNotif, "gapleft 20");

        // Profile Section
        JSeparator sep = new JSeparator(JSeparator.VERTICAL);
        sep.setForeground(new Color(226, 232, 240));
        add(sep, "height 24!, gapleft 10, gapright 10");

        JLabel userName = new JLabel("Admin");
        userName.setFont(new Font("Inter", Font.PLAIN, 14));
        userName.setForeground(new Color(51, 65, 85)); // Slate-700
        add(userName);

        JLabel avatar = new JLabel(FontIcon.of(MaterialDesignA.ACCOUNT_CIRCLE, 32, new Color(148, 163, 184)));
        add(avatar);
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
}
