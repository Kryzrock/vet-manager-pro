package org.example.models;

public class EmpleadoEncargado extends Persona {
    private static EmpleadoEncargado instance;
    private String username;
    private int dni;
    private String password;

    public EmpleadoEncargado(String nombre, String username, int dni, String password) {
        super(nombre);
        this.username = username;
        this.dni = dni;
        this.password = password;
    }

    private EmpleadoEncargado(String nombre, String cargo , int dni , Persona persona) {
        super(nombre);
    }

    public EmpleadoEncargado(String nombre, int dni) {
        super(nombre);
        this.dni = dni;
    }

    public static synchronized EmpleadoEncargado getInstance(String nombre, String cargo, int dni, Persona persona) {
        if (instance == null)
            instance = new EmpleadoEncargado(nombre, cargo, dni , persona);
        return instance;
    }

    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public int getDni() {return dni;}
    public String getPassword() {return password;}

}

