package org.example.models.Mascotas;

import java.util.Date;

public class Gato extends Mascota{
    public Gato(String nombre, Date fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    @Override
    public String obtenerRecomendacionesCuidado() {
        return "El michi necesita cariño";
    }

    @Override
    public String getEspecie() {
        return "gato";
    }
}

