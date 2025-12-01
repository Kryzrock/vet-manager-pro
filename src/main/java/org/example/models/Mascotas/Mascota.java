package org.example.models.Mascotas;

import java.util.Date;

public abstract class Mascota {
    protected String nombre;
    protected Date fechaNacimiento;
    protected double peso;
    protected int id;


    public Mascota(String nombre, Date fechaNacimiento, double peso) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    public Mascota(String nombre, Date fechaNacimiento, double peso,  int id) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public double getPeso() {
        return peso;
    }
    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }
    public int getId() {return id;}

    public abstract String obtenerRecomendacionesCuidado();
    public abstract String getEspecie();
}
