package org.example.models;

public class UserLogeado {
    private static UserLogeado instance;
    private EmpleadoEncargado empleadoEncargado;

    private UserLogeado(){}

    public static UserLogeado getInstance(){
        if(instance == null){
            instance = new UserLogeado();
        }
        return null;
        //return instance;
    }

    public EmpleadoEncargado getEmpleadoEncargado() {
        return empleadoEncargado;
    }
    public void setEmpleadoEncargado(EmpleadoEncargado empleadoEncargado) {
        this.empleadoEncargado = empleadoEncargado;
    }
}
