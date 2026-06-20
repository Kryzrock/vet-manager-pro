package org.example.ui;

import net.miginfocom.swing.MigLayout;
import org.example.ui.components.VetActionToolbar;
import org.example.ui.components.VetPetList;
import org.example.ui.components.VetSearchBar;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

/**
 * MascotasMasterDetailView: Vista principal reestructurada para la Gestión de Mascotas.
 * Implementa el patrón Master-Detail en una sola pantalla con estética Modern SaaS.
 */
public class MascotasMasterDetailView extends JPanel {

    private final VetActionToolbar actionToolbar;
    private final VetSearchBar searchBar;
    private final VetPetList petList;
    private final JPanel detailPlaceholder;
    private final JPanel historyPlaceholder;

    public MascotasMasterDetailView() {
        // Layout Principal: Fila 0 (Toolbar), Fila 1 (Columna Izquierda / Columna Derecha), Fila 2 (Historial)
        setLayout(new MigLayout(
                "fill, insets 20 24 24 24, gap 16", 
                "[320!]16[grow, fill]", 
                "[shrink!]12[grow, fill]16[200!]"
        ));
        setBackground(Color.decode("#F8FAFC")); // Surface Slate-50 background

        // 1. Barra de Herramientas Superior
        actionToolbar = new VetActionToolbar();
        add(actionToolbar, "cell 0 0 2 1, growx");

        // 2. Columna Izquierda (Master: Buscador + Lista)
        JPanel masterPanel = new JPanel(new MigLayout("fill, insets 0, gap 10", "[fill, grow]", "[]10[fill, grow]"));
        masterPanel.setOpaque(false); // Transparente para usar el fondo general

        searchBar = new VetSearchBar();
        petList = new VetPetList();

        masterPanel.add(searchBar, "wrap");
        masterPanel.add(petList, "grow");
        add(masterPanel, "cell 0 1, grow");

        // 3. Columna Derecha (Detail Placeholder)
        detailPlaceholder = new JPanel();
        detailPlaceholder.setBackground(Color.WHITE);
        detailPlaceholder.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1),
                "Área de Detalles",
                TitledBorder.LEADING,
                TitledBorder.TOP,
                new Font("Inter", Font.BOLD, 14),
                Color.decode("#0F172A")
        ));
        add(detailPlaceholder, "cell 1 1, grow");

        // 4. Fila Inferior (History Placeholder)
        historyPlaceholder = new JPanel();
        historyPlaceholder.setBackground(Color.WHITE);
        historyPlaceholder.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1),
                "Historial de Adopciones de la Mascota",
                TitledBorder.LEADING,
                TitledBorder.TOP,
                new Font("Inter", Font.BOLD, 14),
                Color.decode("#0F172A")
        ));
        add(historyPlaceholder, "cell 0 2 2 1, grow");
    }

    // Getters para vinculación en el controlador
    public VetActionToolbar getActionToolbar() {
        return actionToolbar;
    }

    public VetSearchBar getSearchBar() {
        return searchBar;
    }

    public VetPetList getPetList() {
        return petList;
    }

    public JPanel getDetailPlaceholder() {
        return detailPlaceholder;
    }

    public JPanel getHistoryPlaceholder() {
        return historyPlaceholder;
    }
}
