package org.example.domain.recomendaciones;

import java.util.function.Supplier;

/**
 * EspecieItem: Clase de utilidad para usar en comboboxes de selección de especie.
 * Permite resolver de manera polimórfica la recomendación correspondiente sin condicionales.
 */
public class EspecieItem {
    private final String nombre;
    private final Supplier<Recomendacion> recomendacionSupplier;

    public EspecieItem(String nombre, Supplier<Recomendacion> recomendacionSupplier) {
        this.nombre = nombre;
        this.recomendacionSupplier = recomendacionSupplier;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Instancia la recomendación adecuada invocando el Supplier encapsulado.
     * @return Instancia concreta de Recomendacion.
     */
    public Recomendacion crearRecomendacion() {
        return recomendacionSupplier.get();
    }

    @Override
    public String toString() {
        return nombre;
    }
}
