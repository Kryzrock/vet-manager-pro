package org.example.ui.components;

import net.miginfocom.swing.MigLayout;
import org.example.domain.recomendaciones.Recomendacion;
import org.kordamp.ikonli.materialdesign2.MaterialDesignB;
import org.kordamp.ikonli.materialdesign2.MaterialDesignC;
import org.kordamp.ikonli.materialdesign2.MaterialDesignD;
import org.kordamp.ikonli.materialdesign2.MaterialDesignP;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

/**
 * VetRecommendationPanel: Panel dinámico que muestra recomendaciones de cuidado de forma polimórfica.
 * Redibuja su contenido dinámicamente según la especie seleccionada sin condicionales de tipo.
 */
public class VetRecommendationPanel extends JPanel {

    private final JPanel contentPanel;

    public VetRecommendationPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.decode("#E0F2FE")); // Fondo azul claro para resaltar recomendaciones
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#93C5FD"), 1), // Borde azul a juego
                BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        // Subpanel para contener las viñetas dinámicas
        contentPanel = new JPanel(new MigLayout("fillx, insets 0, gapy 8", "[fill, grow]"));
        contentPanel.setOpaque(false);
        add(contentPanel, BorderLayout.CENTER);

        // Estado inicial
        mostrarRecomendacion(null);
    }

    /**
     * Limpia y vuelve a dibujar el panel con las recomendaciones de la especie indicada.
     * @param rec Objeto Recomendacion polimórfico.
     */
    public void mostrarRecomendacion(Recomendacion rec) {
        contentPanel.removeAll();

        // Título del Panel de Recomendaciones
        JLabel lblTitle = new JLabel("RECOMENDACIONES DE CUIDADO");
        lblTitle.setFont(new Font("Inter", Font.BOLD, 11));
        lblTitle.setForeground(Color.decode("#64748B")); // Slate-500
        contentPanel.add(lblTitle, "wrap, gapbottom 4");

        if (rec != null) {
            for (String recomendacion : rec.obtenerRecomendaciones()) {
                String text = recomendacion;
                org.kordamp.ikonli.Ikon iconCode = MaterialDesignP.PAW;
                Color iconColor = Color.decode("#0EA5E9");
                
                if (text.startsWith("🐶")) {
                    text = text.substring(2).trim();
                    iconCode = MaterialDesignD.DOG;
                    iconColor = Color.decode("#0EA5E9");
                } else if (text.startsWith("🐱")) {
                    text = text.substring(2).trim();
                    iconCode = MaterialDesignC.CAT;
                    iconColor = Color.decode("#6366F1");
                } else if (text.startsWith("🐦")) {
                    text = text.substring(2).trim();
                    iconCode = MaterialDesignB.BIRD;
                    iconColor = Color.decode("#10B981");
                }
                
                FontIcon icon = FontIcon.of(iconCode, 20, iconColor);
                icon.setIconSize(20);
                
                JLabel lblBullet = new JLabel(text);
                lblBullet.setIcon(icon);
                lblBullet.setIconTextGap(8);
                lblBullet.setFont(new Font("Inter", Font.PLAIN, 12));
                lblBullet.setForeground(Color.decode("#0F172A")); // Slate-900
                contentPanel.add(lblBullet, "wrap");
            }
        } else {
            JLabel lblEmpty = new JLabel("Seleccione una especie para cargar recomendaciones de cuidado.");
            lblEmpty.setFont(new Font("Inter", Font.ITALIC, 12));
            lblEmpty.setForeground(Color.decode("#64748B"));
            contentPanel.add(lblEmpty, "wrap");
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}
