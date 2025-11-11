package edu.unilibertad.evaluaciones.model;

/**
 * Representa una pregunta con tipo genérico T para la respuesta correcta.
 * Por ejemplo:
 *  - para OM: respuestaCorrecta es List<Integer> (indices correctos)
 *  - para VF: respuestaCorrecta es Boolean
 *  - para Abierta: respuestaCorrecta puede ser String (palabra clave)
 */
public class Pregunta<T> {
    private final String enunciado;
    private final T respuestaCorrecta;
    private final double puntaje; // puntaje máximo de la pregunta

    public Pregunta(String enunciado, T respuestaCorrecta, double puntaje) {
        this.enunciado = enunciado;
        this.respuestaCorrecta = respuestaCorrecta;
        this.puntaje = puntaje;
    }

    public String getEnunciado() { return enunciado; }
    public T getRespuestaCorrecta() { return respuestaCorrecta; }
    public double getPuntaje() { return puntaje; }
}
