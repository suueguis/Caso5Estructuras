package edu.unilibertad.evaluaciones.calificador;

import edu.unilibertad.evaluaciones.model.Evaluacion;
import edu.unilibertad.evaluaciones.model.Respuesta;

/**
 * Interfaz strategy para la calificación.
 * T es el tipo de datos de cada pregunta/respuesta.
 */
public interface Calificador<T> {
    /**
     * Calcula el puntaje (numérico) de una respuesta en la evaluación.
     * Debe devolver puntaje entre 0 y 100 (o se puede normalizar externamente).
     *
     * @param evaluacion la evaluacion completa (para acceder a preguntas, puntajes, etc.)
     * @param respuesta  la respuesta del estudiante
     * @return puntaje obtenido por la respuesta (ej: porcentaje o puntos)
     */
    double calificar(Evaluacion<T> evaluacion, Respuesta<T> respuesta);
}
