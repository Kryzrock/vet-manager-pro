package org.example.models.Mascotas;

import java.util.Date;
import java.util.List;

public class Perro extends Mascota {

    // Constructor para compatibilidad con DAO
    public Perro(String nombre, Date fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    public Perro(String nombre, String raza, Date fechaNacimiento, double peso) {
        super(nombre, raza, fechaNacimiento, peso);
    }

    public Perro(int id, String nombre, String raza, Date fechaNacimiento, double peso) {
        super(id, nombre, raza, fechaNacimiento, peso);
    }

    @Override
    public List<String> obtenerRecomendacionesCuidado() {
        return new java.util.ArrayList<>(List.of(
            "Vacunación anual obligatoria contra Rabia y Parvovirus.",
            "Realizar paseos diarios de al menos 30 minutos para mantener su salud física y mental.",
            "Cepillado regular del pelaje (2-3 veces por semana) para evitar nudos y controlar la caída."
        ));
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }
}


