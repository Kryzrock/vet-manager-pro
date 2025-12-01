package org.example.models;

public class EmpleadoEncargado extends Persona {
    private static EmpleadoEncargado instance;
    private String nombre;
    private String cargo;
    private int dni;

    private EmpleadoEncargado(String nombre, String cargo , int dni , Persona persona) {
        super(nombre);
        this.cargo = cargo;
        this.nombre = nombre;
    }
    public EmpleadoEncargado(String nombre, String cargo , int dni) {
        super(nombre);
        this.cargo = cargo;
        this.dni = dni;
    }

    public static synchronized EmpleadoEncargado getInstance(String nombre, String cargo, int dni, Persona persona) {
        if (instance == null)
            instance = new EmpleadoEncargado(nombre, cargo, dni , persona);
        return instance;
    }

    public String getCargo() {
        return cargo;
    }
    public int getDni() {return dni;}
}

