package org.example.ui;

import net.miginfocom.swing.MigLayout;
import org.example.ui.components.VetActionToolbar;
import org.example.ui.components.VetHistoryTable;
import org.example.ui.components.VetPetForm;
import org.example.ui.components.VetPetList;
import org.example.ui.components.VetSearchBar;

import javax.swing.*;
import java.awt.*;

/**
 * MascotasMasterDetailView: Vista principal reestructurada para la Gestión de Mascotas.
 * Implementa el patrón Master-Detail en una sola pantalla con estética Modern SaaS.
 */
public class MascotasMasterDetailView extends JPanel {

    private final VetActionToolbar actionToolbar;
    private final VetSearchBar searchBar;
    private final VetPetList petList;
    private final VetPetForm petForm;
    private final VetHistoryTable historyTable;

    public MascotasMasterDetailView() {
        // Layout Principal: Fila 0 (Toolbar), Fila 1 (Columna Izquierda / Columna Derecha)
        setLayout(new MigLayout(
                "fill, insets 20 24 24 24, gap 16", 
                "[320!]16[grow, fill]", 
                "[]12[grow, fill]"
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

        // 3. Columna Derecha (Panel contenedor con scroll que integra Detalle e Historial)
        petForm = new VetPetForm();
        historyTable = new VetHistoryTable();

        JPanel detailContainer = new JPanel(new MigLayout("wrap 1, fillx, insets 0", "[fill]"));
        detailContainer.setOpaque(false);
        detailContainer.add(petForm, "growx");
        detailContainer.add(historyTable, "growx, gaptotop 16");

        JScrollPane detailScrollPane = new JScrollPane(detailContainer);
        detailScrollPane.setBorder(BorderFactory.createEmptyBorder());
        detailScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        detailScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        detailScrollPane.setOpaque(false);
        detailScrollPane.getViewport().setOpaque(false);

        add(detailScrollPane, "cell 1 1, grow");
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

    public VetPetForm getPetForm() {
        return petForm;
    }

    public VetHistoryTable getHistoryTable() {
        return historyTable;
    }
}
