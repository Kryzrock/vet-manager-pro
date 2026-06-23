package org.example.domain.recomendaciones;

import java.util.List;

/**
 * RecomendacionPerro: Recomendaciones específicas para el cuidado de perros.
 */
public class RecomendacionPerro extends Recomendacion {
    @Override
    public List<String> obtenerRecomendaciones() {
        return new java.util.ArrayList<>(List.of(
            "🐶 Paseos diarios de al menos 30 minutos para mantener salud física y mental.",
            "🐶 Vacunación anual obligatoria contra Rabia, Parvovirus y Moquillo.",
            "🐶 Cepillado regular del pelaje (2-3 veces por semana) para controlar la caída."
        ));
    }
}
