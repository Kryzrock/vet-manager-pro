package org.example.models;

import org.example.models.Mascotas.Mascota;

public class Adopcion {
    private Adoptante adoptante;
    private Mascota mascota;
    private EmpleadoEncargado empleadoEncargado;

    public Adopcion(Mascota mascota, EmpleadoEncargado empleadoEncargado, Adoptante adoptante) {
        this.adoptante = adoptante;
        this.mascota = mascota;
        this.empleadoEncargado = empleadoEncargado;
    }

    public Adoptante getAdoptante() {
        return adoptante;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public EmpleadoEncargado getEmpleadoEncargado() {
        return empleadoEncargado;
    }

   /* public void imprimir(){
        new Ticket().generarticket(this);
    }*/

}
