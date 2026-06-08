package org.example.ui.components;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

/**
 * VetMetricCard: Componente premium para mostrar métricas en el dashboard.
 * Estilo Shadcn UI: Borde fino, radio de 10px y alta legibilidad.
 */
public class VetMetricCard extends JPanel {

    public VetMetricCard(String title, String value, Ikon iconCode, Color iconColor) {
        setLayout(new MigLayout("insets 16", "[fill, grow][]", "[]4[]"));
        
        setBackground(Color.WHITE);
        putClientProperty(FlatClientProperties.STYLE, "" +
                "arc: 10;" +
                "borderWidth: 1;" +
                "borderColor: #e2e8f0;"); // Slate-200

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Inter", Font.PLAIN, 13));
        lblTitle.setForeground(new Color(100, 116, 139)); // Slate-500

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Inter", Font.BOLD, 24));
        lblValue.setForeground(new Color(15, 23, 42)); // Slate-900

        FontIcon icon = FontIcon.of(iconCode, 24, iconColor);
        JLabel lblIcon = new JLabel(icon);

        add(lblTitle);
        add(lblIcon, "spany 2, right, center");
        add(lblValue, "newline");
    }
}
