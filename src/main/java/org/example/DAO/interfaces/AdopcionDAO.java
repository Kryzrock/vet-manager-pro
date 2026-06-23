package org.example.DAO.interfaces;

import org.example.models.Adopcion;

import java.util.List;

public interface AdopcionDAO {
    public boolean guardarAdopcion(Adopcion adopcion);
    public List<Adopcion> obtenerAdopciones();
    public Adopcion obtenerAdopcionPorId(int id);
    public boolean estaMascotaAdoptada(int mascotaId);
    public List<Adopcion> buscarPorMascotaId(int mascotaId);
    public int count();
}
