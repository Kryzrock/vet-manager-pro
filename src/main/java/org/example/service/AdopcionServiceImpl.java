package org.example.service;

import org.example.DAO.interfaces.AdopcionDAO;
import org.example.DAO.interfaces.AdoptanteDAO;
import org.example.DAO.interfaces.MascotaDAO;
import org.example.models.Adopcion;
import org.example.service.interfaces.AdopcionService;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class AdopcionServiceImpl implements AdopcionService {

    private final AdopcionDAO adopcionDAO;
    private final AdoptanteDAO adoptanteDAO;
    private final MascotaDAO mascotaDAO;

    public AdopcionServiceImpl(AdopcionDAO adopcionDAO, AdoptanteDAO adoptanteDAO, MascotaDAO mascotaDAO) {
        this.adopcionDAO = adopcionDAO;
        this.adoptanteDAO = adoptanteDAO;
        this.mascotaDAO = mascotaDAO;
    }

    @Override
    public void registrarAdopcion(Adopcion adopcion) throws Exception {
        // 1. Validaciones de nulos
        if (adopcion == null) {
            throw new Exception("La adopción no puede ser nula.");
        }
        if (adopcion.getAdoptante() == null) {
            throw new Exception("El adoptante es obligatorio.");
        }
        if (adopcion.getMascota() == null) {
            throw new Exception("La mascota es obligatoria.");
        }
        if (adopcion.getEmpleadoEncargado() == null) {
            throw new Exception("El empleado encargado es obligatorio.");
        }

        // 2. Verificar existencia del Adoptante en la BD
        if (adoptanteDAO.obtenerAdoptantePorDNI(adopcion.getAdoptante().getDni()) == null) {
            throw new Exception("El adoptante con DNI " + adopcion.getAdoptante().getDni() + " no existe en el sistema.");
        }

        // 3. Verificar existencia de la Mascota en la BD
        if (mascotaDAO.obtenerMascotaPorDNI(adopcion.getMascota().getId()) == null) {
            throw new Exception("La mascota con ID " + adopcion.getMascota().getId() + " no existe en el sistema.");
        }

        // 4. Verificar que la mascota no esté ya adoptada
        if (adopcionDAO.estaMascotaAdoptada(adopcion.getMascota().getId())) {
            throw new Exception("La mascota '" + adopcion.getMascota().getNombre() + "' ya ha sido adoptada anteriormente.");
        }

        // 5. Guardar la adopción
        boolean exito = adopcionDAO.guardarAdopcion(adopcion);
        if (!exito) {
            throw new Exception("Error interno al intentar guardar la adopción en la base de datos.");
        }
    }

    @Override
    public List<Adopcion> listarAdopciones() {
        return adopcionDAO.obtenerAdopciones();
    }

    @Override
    public Adopcion buscarAdopcionPorId(int id) {
        return adopcionDAO.obtenerAdopcionPorId(id);
    }

    @Override
    public void exportarReporteAdopciones(File archivo) throws Exception {
        List<Adopcion> adopciones = adopcionDAO.obtenerAdopciones();
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            // Cabecera del CSV
            writer.write("ID Adopcion,Fecha,Mascota,Adoptante,Empleado");
            writer.newLine();
            
            for (Adopcion a : adopciones) {
                String linea = String.format("%d,%s,%s,%s,%s",
                        a.getId(),
                        a.getFechaAdopcion().toString(),
                        a.getMascota().getNombre(),
                        a.getAdoptante().getNombre(),
                        a.getEmpleadoEncargado().getNombre()
                );
                writer.write(linea);
                writer.newLine();
            }
        } catch (Exception e) {
            throw new Exception("Error al exportar el archivo CSV: " + e.getMessage());
        }
    }
}
