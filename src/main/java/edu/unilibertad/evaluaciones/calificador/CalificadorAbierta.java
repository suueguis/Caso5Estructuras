package edu.unilibertad.evaluaciones.calificador;

import edu.unilibertad.evaluaciones.model.*;

/**
 * Calificador para preguntas abiertas.
 * Estrategia simple: si la respuesta contiene la palabra clave de la respuestaCorrecta -> puntaje total,
 * si no -> 0. Se puede mejorar con NLP pero para el taller basta esto.
 */
public class CalificadorAbierta implements Calificador<String> {
    @Override
    public double calificar(Evaluacion<String> evaluacion, Respuesta<String> respuesta) {
        double total = 0.0;
        String student = respuesta.getValor() == null ? "" : respuesta.getValor().toLowerCase();
        for (Pregunta<String> q : evaluacion.getPreguntas()) {
            String clave = q.getRespuestaCorrecta() == null ? "" : q.getRespuestaCorrecta().toLowerCase();
            if (!clave.isEmpty() && student.contains(clave)) {
                total += q.getPuntaje();
            } else {
                // asigna 0 si no contiene
            }
        }
        return total;
    }
}
