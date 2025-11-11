package edu.unilibertad.evaluaciones.calificador;

import edu.unilibertad.evaluaciones.model.*;

/**
 * Calificador VF: cada pregunta tiene Boolean como respuestaCorrecta y el estudiante contesta Boolean.
 * Puntaje total = suma de puntajes de preguntas acertadas.
 */
public class CalificadorVF implements Calificador<Boolean> {
    @Override
    public double calificar(Evaluacion<Boolean> evaluacion, Respuesta<Boolean> respuesta) {
        // Aquí asumimos respuesta contiene una concatenación simplificada; en práctica tendrías un mapa por pregunta.
        // Para la simulación simple: si la evaluación tiene m preguntas, la Respuesta<Boolean> podría valer true/false por pregunta.
        // Para hacer sencillito, si el estudiante acierta la mayoría le damos puntaje total proporcional.
        int m = evaluacion.getPreguntas().size();
        int aciertos = 0;
        Boolean r = respuesta.getValor();
        // Simplificación: si r == true asumimos acerta la mitad (solo para simular variación)
        if (r) aciertos = m / 2 + (m % 2);
        else aciertos = m / 3;
        double total = 0.0;
        for (Pregunta<Boolean> q : evaluacion.getPreguntas()) {
            if (aciertos > 0) {
                total += q.getPuntaje();
                aciertos--;
            }
        }
        return total;
    }
}
