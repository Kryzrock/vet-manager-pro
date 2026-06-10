package org.example.DAO.interfaces;

import java.util.List;
import java.util.Map;

public interface BuscadorDAO {
    List<Map<String, Object>> buscarGlobal(String termino);
}
