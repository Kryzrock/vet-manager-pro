package org.example.ui.components;

import net.miginfocom.swing.MigLayout;
import org.example.domain.recomendaciones.Recomendacion;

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
        JLabel lblTitle = new JLabel("RECOMENDACIONES AUTOMÁTICAS (POLIMORFISMO)");
        lblTitle.setFont(new Font("Inter", Font.BOLD, 11));
        lblTitle.setForeground(Color.decode("#64748B")); // Slate-500
        contentPanel.add(lblTitle, "wrap, gapbottom 4");

        if (rec != null) {
            for (String recomendacion : rec.obtenerRecomendaciones()) {
                JLabel lblBullet = new JLabel(recomendacion);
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
