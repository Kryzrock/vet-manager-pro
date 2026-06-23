package org.example.ui;

import net.miginfocom.swing.MigLayout;
import org.kordamp.ikonli.materialdesign2.MaterialDesignD;
import org.kordamp.ikonli.materialdesign2.MaterialDesignP;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

/**
 * BackupView: Vista para la gestión de respaldos y exportación de datos.
 * Sigue el sistema de diseño Shadcn UI.
 */
public class BackupView extends JPanel {

    private final JButton btnGenerarBackup;
    private final JButton btnExportarPDF;

    public BackupView() {
        setLayout(new MigLayout("fill, insets 40", "[grow, center]", "[][grow, center]"));
        setBackground(Color.decode("#F8FAFC"));

        // Contenedor principal (Card)
        JPanel card = new JPanel(new MigLayout("wrap, insets 30, fillx", "[fill]"));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1));

        // Título
        JLabel titleLabel = new JLabel("<html>Respaldo y Seguridad de Datos</html>");
        titleLabel.setFont(new Font("Inter", Font.BOLD, 20));
        titleLabel.setForeground(Color.decode("#0F172A"));
        card.add(titleLabel, "gapbottom 10, wmin 0");

        JLabel subtitleLabel = new JLabel("<html>Gestione las copias de seguridad de la base de datos y exportaciones del sistema.</html>");
        subtitleLabel.setFont(new Font("Inter", Font.PLAIN, 13));
        subtitleLabel.setForeground(Color.decode("#64748B"));
        card.add(subtitleLabel, "gapbottom 30, wmin 0");

        card.add(new JSeparator(), "growx, gapbottom 20");

        // Botón 1: Generar Backup SQL
        btnGenerarBackup = new JButton("Generar Backup SQL", FontIcon.of(MaterialDesignD.DATABASE_EXPORT, 20, Color.WHITE));
        btnGenerarBackup.setBackground(Color.decode("#0EA5E9")); // Primary
        btnGenerarBackup.setForeground(Color.WHITE);
        btnGenerarBackup.setFont(new Font("Inter", Font.BOLD, 14));
        btnGenerarBackup.setFocusPainted(false);
        btnGenerarBackup.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.add(btnGenerarBackup, "h 45!, gapbottom 15");

        // Botón 2: Exportar PDF (Placeholder)
        btnExportarPDF = new JButton("Exportar Adopción a PDF (Próximamente)", FontIcon.of(MaterialDesignP.PDF_BOX, 20, Color.decode("#94A3B8")));
        btnExportarPDF.setEnabled(false);
        btnExportarPDF.setToolTipText("Esta funcionalidad está en desarrollo.");
        btnExportarPDF.setFont(new Font("Inter", Font.BOLD, 14));
        btnExportarPDF.setFocusPainted(false);
        card.add(btnExportarPDF, "h 45!");

        add(card, "width 500!");
    }

    public JButton getBtnGenerarBackup() {
        return btnGenerarBackup;
    }
}
