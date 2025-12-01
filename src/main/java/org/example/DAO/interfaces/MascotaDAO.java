package org.example.DAO.interfaces;

import org.example.models.Mascotas.Mascota;
import org.example.models.Mascotas.Perro;
import org.example.models.Mascotas.Gato;

import java.util.List;


public interface MascotaDAO {
    public Mascota guardarMascota(Mascota mascota);
    public List<Mascota> obtenerMascotas();
    public Mascota obtenerMascotaPorDNI(int id);
    public void actualizarMascota(Mascota mascota, int id);
    public void borrarMascota(int id);
}
