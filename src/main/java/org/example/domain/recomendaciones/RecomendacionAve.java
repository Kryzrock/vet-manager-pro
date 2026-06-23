package org.example.domain.recomendaciones;

import java.util.List;

/**
 * RecomendacionAve: Recomendaciones específicas para el cuidado de aves domésticas.
 */
public class RecomendacionAve extends Recomendacion {
    @Override
    public List<String> obtenerRecomendaciones() {
        return new java.util.ArrayList<>(List.of(
            "🐦 Proveer una jaula lo suficientemente espaciosa con perchas de ramas naturales.",
            "🐦 Ofrecer una dieta balanceada de mixtura de semillas de calidad, frutas y verduras frescas.",
            "🐦 Cambiar el agua de bebida y limpieza de bandejas diariamente para prevenir infecciones."
        ));
    }
}
