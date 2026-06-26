package org.example.ui.components;

import net.miginfocom.swing.MigLayout;
import org.example.models.Mascotas.Mascota;
import org.kordamp.ikonli.materialdesign2.MaterialDesignB;
import org.kordamp.ikonli.materialdesign2.MaterialDesignC;
import org.kordamp.ikonli.materialdesign2.MaterialDesignD;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

/**
 * VetPetList: Lista de alta densidad para la columna izquierda (Master).
 * Muestra el nombre, raza e icono de la especie (🐶 o 🐱).
 * Incluye un estado vacío ("No hay mascotas") diseñado con elegancia SaaS.
 */
public class VetPetList extends JPanel {

    private final JList<Mascota> list;
    private final DefaultListModel<Mascota> model;
    private final JPanel emptyPanel;
    private final CardLayout cardLayout;

    public VetPetList() {
        cardLayout = new CardLayout();
        setLayout(cardLayout);
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1)); // Border Slate-200

        // Inicializar modelo y lista
        model = new DefaultListModel<>();
        list = new JList<>(model);
        list.setCellRenderer(new PetListCellRenderer());
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setBackground(Color.WHITE);
        
        // JScrollPane para scrollbar nativo
        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Panel de Estado Vacío
        emptyPanel = new JPanel(new GridBagLayout());
        emptyPanel.setBackground(Color.WHITE);
        
        JLabel lblEmpty = new JLabel("No hay mascotas", SwingConstants.CENTER);
        lblEmpty.setFont(new Font("Inter", Font.PLAIN, 13));
        lblEmpty.setForeground(Color.decode("#64748B")); // Slate-500
        emptyPanel.add(lblEmpty);

        add(scrollPane, "LIST");
        add(emptyPanel, "EMPTY");
        
        updateView();
    }

    /**
     * Alterna la visualización entre la lista y el estado vacío según la cantidad de ítems.
     */
    public void updateView() {
        if (model.isEmpty()) {
            cardLayout.show(this, "EMPTY");
        } else {
            cardLayout.show(this, "LIST");
        }
    }

    public JList<Mascota> getList() {
        return list;
    }

    public DefaultListModel<Mascota> getModel() {
        return model;
    }

    /**
     * Renderizador personalizado de alta densidad para los elementos de la lista de mascotas.
     */
    private static class PetListCellRenderer extends JPanel implements ListCellRenderer<Mascota> {
        private final JLabel lblIcon;
        private final JLabel lblName;
        private final JLabel lblBreed;

        public PetListCellRenderer() {
            setLayout(new MigLayout("insets 10 12 10 12, fillx", "[][]", "[]2[]"));
            
            // Icono de especie (Emoji grande)
            lblIcon = new JLabel();
            lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
            
            // Nombre de la mascota (Negrita)
            lblName = new JLabel();
            lblName.setFont(new Font("Inter", Font.BOLD, 13));
            
            // Raza de la mascota (Secundario/Muted)
            lblBreed = new JLabel();
            lblBreed.setFont(new Font("Inter", Font.PLAIN, 11));
            lblBreed.setForeground(Color.decode("#64748B")); // Slate-500
            
            add(lblIcon, "spany 2, left, center");
            add(lblName, "wrap");
            add(lblBreed);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Mascota> list, Mascota mascota, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            if (mascota == null) return this;
            
            lblName.setText(mascota.getNombre());
            
            String razaText = (mascota.getRaza() != null && !mascota.getRaza().trim().isEmpty()) 
                    ? mascota.getRaza() 
                    : "Raza no especificada";
            lblBreed.setText(razaText);
            
            // Iconografía basada en la especie
            String especie = mascota.getEspecie();
            lblIcon.setIcon(null);
            lblIcon.setText("");
            
            org.kordamp.ikonli.Ikon iconCode = null;
            Color iconColor = null;
            
            if ("Perro".equalsIgnoreCase(especie)) {
                iconCode = MaterialDesignD.DOG;
                iconColor = isSelected ? Color.decode("#0F172A") : Color.decode("#0EA5E9");
            } else if ("Gato".equalsIgnoreCase(especie)) {
                iconCode = MaterialDesignC.CAT;
                iconColor = isSelected ? Color.decode("#0F172A") : Color.decode("#6366F1");
            } else if ("Ave".equalsIgnoreCase(especie)) {
                iconCode = MaterialDesignB.BIRD;
                iconColor = isSelected ? Color.decode("#0F172A") : Color.decode("#10B981");
            }
            
            if (iconCode != null) {
                lblIcon.setIcon(FontIcon.of(iconCode, 18, iconColor));
            } else {
                lblIcon.setText("🐾");
            }
            
            // Estados visuales (Foco/Selección)
            if (isSelected) {
                setBackground(Color.decode("#F1F5F9")); // Slate-100 para selección
                lblName.setForeground(Color.decode("#0F172A")); // Slate-900
                lblBreed.setForeground(Color.decode("#475569")); // Slate-600
                setBorder(BorderFactory.createMatteBorder(0, 4, 0, 0, Color.decode("#0F172A"))); // Indicador lateral izquierdo oscuro (Shadcn UI style)
            } else {
                setBackground(Color.WHITE);
                lblName.setForeground(Color.decode("#0F172A")); // Slate-900
                lblBreed.setForeground(Color.decode("#64748B")); // Slate-500
                setBorder(BorderFactory.createEmptyBorder(0, 4, 0, 0)); // Mantener padding para alineación
            }
            
            return this;
        }
    }
}
