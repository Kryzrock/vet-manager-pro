package org.example.models;

import java.util.Date;

public class Adoptante extends Persona{
    private int edad;
    private String direccion;
    private int dni;

    public Adoptante(String nombre, int edad, String direccion, int dni) {
        super(nombre);
        this.edad = edad;
        this.direccion = direccion;
        this.dni = dni;
    }

    public int getEdad() {
        return edad;
    }
    public String getDireccion() {
        return direccion;
    }
    public int getDni() {
        return dni;
    }
}
