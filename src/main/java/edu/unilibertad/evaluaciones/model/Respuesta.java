package edu.unilibertad.evaluaciones.model;

/**
 * Respuesta genérica: wrapper para la respuesta del estudiante.
 */
public class Respuesta<T> {
    private final T valor;

    public Respuesta(T valor) { this.valor = valor; }
    public T getValor() { return valor; }
}
