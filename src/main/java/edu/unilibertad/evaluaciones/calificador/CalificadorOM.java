package edu.unilibertad.evaluaciones.calificador;

import edu.unilibertad.evaluaciones.model.*;

import java.util.*;

/**
 * Calificador para evaluación de opción múltiple.
 * - La respuesta correcta en cada Pregunta es List<Integer> con indices correctos.
 * - La Respuesta del estudiante es List<Integer> con indices seleccionados.
 *
 * Estrategia: para cada pregunta, si coincide exactamente -> obtiene puntaje completo;
 * si hay aciertos parciales (subconjunto) se da proporcionalmente; si selecciona extras -> penaliza parcialmente.
 */
public class CalificadorOM implements Calificador<List<Integer>> {

    @Override
    public double calificar(Evaluacion<List<Integer>> evaluacion, Respuesta<List<Integer>> respuesta) {
        List<Pregunta<List<Integer>>> preguntas = evaluacion.getPreguntas();
        List<Integer> resp = respuesta.getValor();
        // En la simulación, la "respuesta" corresponderá a la concatenación de todas las respuestas
        // pero para simplificar cada Evaluacion tendrá 1 "Respuesta" que contenga todas las respuestas por pregunta.
        // Implementación simple: asumimos resp contiene por pregunta un único entero (para preguntas single choice)
        // Aquí implementamos scoring por pregunta iterando por indice.
        int m = preguntas.size();
        double totalPoints = 0.0;
        // Interpretamos resp: si el estudiante da una respuesta por pregunta en la misma posición
        for (int i = 0; i < m && i < resp.size(); i++) {
            Pregunta<List<Integer>> q = preguntas.get(i);
            List<Integer> correct = q.getRespuestaCorrecta();
            int selected = resp.get(i);
            if (correct.contains(selected)) {
                totalPoints += q.getPuntaje(); // acierto
            } else {
                // 0 puntos; no penalizamos fuertemente para simplicidad
            }
        }
        return totalPoints; // puntaje en puntos (no %)
    }
}
