package org.example.service.interfaces;

import org.example.models.Adopcion;
import java.io.File;
import java.util.List;

public interface AdopcionService {
    void registrarAdopcion(Adopcion adopcion) throws Exception;
    List<Adopcion> listarAdopciones();
    Adopcion buscarAdopcionPorId(int id);
    void exportarReporteAdopciones(File archivo) throws Exception;
}
