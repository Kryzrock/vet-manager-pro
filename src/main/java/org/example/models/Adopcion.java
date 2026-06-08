package org.example.models;

import org.example.models.Mascotas.Mascota;
import java.time.LocalDate;

public class Adopcion {
    private int id;
    private Adoptante adoptante;
    private Mascota mascota;
    private EmpleadoEncargado empleadoEncargado;
    private LocalDate fechaAdopcion;

    public Adopcion(Mascota mascota, EmpleadoEncargado empleadoEncargado, Adoptante adoptante) {
        this.adoptante = adoptante;
        this.mascota = mascota;
        this.empleadoEncargado = empleadoEncargado;
        this.fechaAdopcion = LocalDate.now(); // Fecha por defecto
    }

    public Adopcion(int id, Mascota mascota, EmpleadoEncargado empleadoEncargado, Adoptante adoptante, LocalDate fechaAdopcion) {
        this.id = id;
        this.adoptante = adoptante;
        this.mascota = mascota;
        this.empleadoEncargado = empleadoEncargado;
        this.fechaAdopcion = fechaAdopcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public LocalDate getFechaAdopcion() {
        return fechaAdopcion;
    }

    public void setFechaAdopcion(LocalDate fechaAdopcion) {
        this.fechaAdopcion = fechaAdopcion;
    }
}
