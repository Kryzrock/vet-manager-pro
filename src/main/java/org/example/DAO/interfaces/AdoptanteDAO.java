package org.example.DAO.interfaces;

import org.example.models.Adoptante;
import org.example.models.EmpleadoEncargado;
import org.example.models.Persona;

import java.util.List;

public interface AdoptanteDAO {

    public Adoptante guardarAdoptante(Adoptante adoptante);

    public List<Adoptante> obtenerTodosAdoptantes();

    public Adoptante obtenerAdoptantePorDNI(int dni);

    public void actualizarAdoptante(Adoptante adoptante, int dni );

    public void borrarAdoptante(int dni) ;
}
