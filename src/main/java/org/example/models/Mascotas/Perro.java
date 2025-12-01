package org.example.models.Mascotas;

import java.util.Date;

public class Perro extends Mascota{
    public Perro(String nombre, Date fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    @Override
    public String obtenerRecomendacionesCuidado() {
        return "LLevar bolsita para la caca de firulais";
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }
}


