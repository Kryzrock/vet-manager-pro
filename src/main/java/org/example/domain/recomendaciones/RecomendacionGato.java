package org.example.domain.recomendaciones;

import java.util.List;

/**
 * RecomendacionGato: Recomendaciones específicas para el cuidado de gatos.
 */
public class RecomendacionGato extends Recomendacion {
    @Override
    public List<String> obtenerRecomendaciones() {
        return new java.util.ArrayList<>(List.of(
            "🐱 Mantener la caja de arena limpia diariamente en un lugar tranquilo.",
            "🐱 Proveer rascadores verticales y horizontales para evitar el estrés.",
            "🐱 Asegurar una dieta alta en proteínas y agua fresca siempre corriente o limpia."
        ));
    }
}
