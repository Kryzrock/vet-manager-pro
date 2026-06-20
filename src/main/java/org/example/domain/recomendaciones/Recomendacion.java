package org.example.domain.recomendaciones;

import java.util.List;

/**
 * Recomendacion: Clase abstracta que define el contrato para obtener recomendaciones
 * de cuidado específicas de cada especie de forma polimórfica.
 */
public abstract class Recomendacion {
    /**
     * Devuelve una lista de recomendaciones para el cuidado de la mascota.
     * @return Lista de strings con recomendaciones.
     */
    public abstract List<String> obtenerRecomendaciones();
}
