package org.example.models.Mascotas;

import java.util.Date;
import java.util.List;

public class Gato extends Mascota {

    // Constructor para compatibilidad con DAO
    public Gato(String nombre, Date fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    public Gato(String nombre, String raza, Date fechaNacimiento, double peso) {
        super(nombre, raza, fechaNacimiento, peso);
    }

    public Gato(int id, String nombre, String raza, Date fechaNacimiento, double peso) {
        super(id, nombre, raza, fechaNacimiento, peso);
    }

    @Override
    public List<String> obtenerRecomendacionesCuidado() {
        return new java.util.ArrayList<>(List.of(
            "Proveer rascadores adecuados para el mantenimiento de sus uñas y reducir el estrés.",
            "Limpiar la caja de arena diariamente y realizar un cambio total semanalmente.",
            "Asegurar una dieta alta en proteínas y mantener agua fresca siempre disponible."
        ));
    }

    @Override
    public String getEspecie() {
        return "Gato";
    }
}

