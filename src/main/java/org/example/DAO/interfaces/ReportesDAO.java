package org.example.DAO.interfaces;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface ReportesDAO {
    List<Map<String, Object>> obtenerTop3MascotasAdoptadas();
    List<Map<String, Object>> obtenerTopEmpleadosAdopciones();
    List<Map<String, Object>> obtenerAdopcionesPorEspecie();
    List<Map<String, Object>> obtenerAdopcionesPorRangoFecha(LocalDate inicio, LocalDate fin);
}
