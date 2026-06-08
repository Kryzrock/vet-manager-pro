package org.example.ui.components;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.materialdesign2.MaterialDesignL;
import org.kordamp.ikonli.materialdesign2.MaterialDesignP;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * VetSidebar: Navegación lateral profesional.
 * Gestiona estados visuales (Normal, Hover, Activo) estilo SaaS.
 * Corregido: Espaciado vertical y limpieza de renderizado de fondo.
 */
public class VetSidebar extends JPanel {

    private final List<JButton> menuButtons = new ArrayList<>();
    private JButton activeButton = null;
    private final JPanel menuContainer;
    private JButton btnLogout;

    public VetSidebar() {
        setLayout(new MigLayout("wrap, fillx, insets 24 16 24 16", "[fill]", "[]32[]push[]"));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(226, 232, 240))); // Slate-200
        setPreferredSize(new Dimension(240, 0));

        // Logo Section
        JLabel brand = new JLabel("VetManager", FontIcon.of(MaterialDesignP.PAW, 24, new Color(14, 165, 233)), SwingConstants.LEFT);
        brand.setFont(new Font("Inter", Font.BOLD, 20));
        brand.setIconTextGap(10);
        add(brand, "gapbottom 20");

        // Container for menu items with vertical gap of 6px
        menuContainer = new JPanel(new MigLayout("wrap, fillx, insets 0", "[fill]", "[]6[]"));
        menuContainer.setOpaque(false);
        add(menuContainer, "growy");

        // Footer Section: Logout
        initFooter();
    }

    private void initFooter() {
        btnLogout = createMenuButton("Cerrar Sesión", MaterialDesignL.LOGOUT);
        btnLogout.setForeground(new Color(100, 116, 139));
        ((FontIcon) btnLogout.getIcon()).setIconColor(new Color(100, 116, 139));
        add(btnLogout, "gaptop 20");
    }

    public JButton addMenuItem(String text, Ikon iconCode) {
        JButton btn = createMenuButton(text, iconCode);
        menuButtons.add(btn);
        
        if (activeButton == null) {
            setActiveButton(btn);
        }

        menuContainer.add(btn);
        return btn;
    }

    private JButton createMenuButton(String text, Ikon iconCode) {
        FontIcon icon = FontIcon.of(iconCode, 18, new Color(100, 116, 139));
        JButton btn = new JButton(text, icon);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(12);
        btn.setFont(new Font("Inter", Font.PLAIN, 14));
        btn.setForeground(new Color(100, 116, 139));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(false); // Por defecto no opaco para evitar sombreados
        btn.setContentAreaFilled(false);
        
        // Estilo Base con Borde Transparente de 3px para evitar saltos
        btn.setBorder(BorderFactory.createMatteBorder(0, 3, 0, 0, new Color(0,0,0,0)));
        
        btn.putClientProperty(FlatClientProperties.STYLE, "" +
                "arc: 8;" +
                "borderWidth: 0;" +
                "focusWidth: 0;" +
                "innerFocusWidth: 0;" +
                "buttonType: borderless;" +
                "margin: 8,12,8,12;" +
                "hoverBackground: #f1f5f9;");

        // MouseListener para asegurar limpieza visual
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (btn != activeButton) {
                    btn.setContentAreaFilled(true);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (btn != activeButton) {
                    btn.setContentAreaFilled(false);
                }
                btn.repaint();
            }
        });

        btn.addActionListener(e -> {
            if (menuButtons.contains(btn)) {
                setActiveButton(btn);
            }
        });

        return btn;
    }

    public void setActiveButton(JButton button) {
        // 1. Restaurar el botón anteriormente activo al estado Normal
        if (activeButton != null) {
            activeButton.setBackground(null);
            activeButton.setOpaque(false);
            activeButton.setContentAreaFilled(false);
            activeButton.setForeground(new Color(100, 116, 139));
            ((FontIcon) activeButton.getIcon()).setIconColor(new Color(100, 116, 139));
            activeButton.setBorder(BorderFactory.createMatteBorder(0, 3, 0, 0, new Color(0,0,0,0)));
            activeButton.setFont(new Font("Inter", Font.PLAIN, 14));
            activeButton.repaint();
        }

        // 2. Establecer el nuevo botón activo
        activeButton = button;
        
        // 3. Aplicar estilo Activo
        activeButton.setOpaque(true);
        activeButton.setContentAreaFilled(true);
        activeButton.setBackground(new Color(226, 232, 240)); // Slate-200
        activeButton.setForeground(new Color(15, 23, 42)); // Slate-900
        ((FontIcon) activeButton.getIcon()).setIconColor(new Color(14, 165, 233)); // Sky Blue-500
        activeButton.setBorder(BorderFactory.createMatteBorder(0, 3, 0, 0, new Color(14, 165, 233)));
        activeButton.setFont(new Font("Inter", Font.BOLD, 14));
        activeButton.repaint();
    }

    public JButton getBtnLogout() {
        return btnLogout;
    }
}
