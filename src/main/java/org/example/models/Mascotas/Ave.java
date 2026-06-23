package org.example.models.Mascotas;

import java.util.Date;
import java.util.List;

/**
 * Ave: Modelo de dominio que representa a una mascota ave.
 */
public class Ave extends Mascota {

    public Ave(String nombre, Date fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    public Ave(String nombre, String raza, Date fechaNacimiento, double peso) {
        super(nombre, raza, fechaNacimiento, peso);
    }

    public Ave(int id, String nombre, String raza, Date fechaNacimiento, double peso) {
        super(id, nombre, raza, fechaNacimiento, peso);
    }

    @Override
    public List<String> obtenerRecomendacionesCuidado() {
        return new java.util.ArrayList<>(List.of(
            "🐦 Jaula espaciosa con perchas naturales.",
            "🐦 Dieta balanceada de semillas, frutas y verduras.",
            "🐦 Limpieza de jaula y agua fresca diariamente."
        ));
    }

    @Override
    public String getEspecie() {
        return "Ave";
    }
}
