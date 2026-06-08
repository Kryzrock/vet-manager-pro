package org.example.models.Mascotas;

import java.util.Date;
import java.util.List;

public abstract class Mascota {
    protected int id;
    protected String nombre;
    protected String raza;
    protected Date fechaNacimiento;
    protected double peso;

    // Constructores existentes (para compatibilidad con DAO actual)
    public Mascota(String nombre, Date fechaNacimiento, double peso) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    public Mascota(String nombre, Date fechaNacimiento, double peso, int id) {
        this.id = id;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    // Nuevos constructores (incluyendo raza)
    public Mascota(String nombre, String raza, Date fechaNacimiento, double peso) {
        this.nombre = nombre;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    public Mascota(int id, String nombre, String raza, Date fechaNacimiento, double peso) {
        this.id = id;
        this.nombre = nombre;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    /**
     * Contrato Polimórfico: Asociar una mascota a múltiples recomendaciones según especie.
     * @return Lista inmutable de recomendaciones.
     */
    public abstract List<String> obtenerRecomendacionesCuidado();

    public abstract String getEspecie();
}
