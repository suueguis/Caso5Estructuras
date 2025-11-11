package edu.unilibertad.evaluaciones;

import edu.unilibertad.evaluaciones.calificador.*;
import edu.unilibertad.evaluaciones.model.*;

import java.util.*;

/**
 * Clase utilitaria para generar evaluaciones y respuestas aleatorias para la simulación.
 * No es obligatoria, pero facilita crear las 5000 evaluaciones.
 */
public class GeneradorEvaluaciones {

    public static Evaluacion<List<Integer>> generarOM(String docente, String titulo, Date fecha, Random rnd) {
        int preguntas = 5 + rnd.nextInt(6); // entre 5 y 10 preguntas
        List<Pregunta<List<Integer>>> lista = new ArrayList<>();
        for (int i = 0; i < preguntas; i++) {
            // respuesta correcta: un indice [0..3]
            List<Integer> correct = Collections.singletonList(rnd.nextInt(4));
            lista.add(new Pregunta<>("OM Pregunta " + (i+1), correct, 1.0)); // cada pregunta vale 1 punto
        }
        Evaluacion<List<Integer>> ev = new Evaluacion<>(docente, titulo, fecha, lista, new CalificadorOM());
        // Registrar una "respuesta" por evaluación (simulación): lista de indices elegidos
        List<Integer> resp = new ArrayList<>();
        for (int i = 0; i < preguntas; i++) {
            resp.add(rnd.nextInt(4));
        }
        ev.registrarRespuesta("estudiante_sim_" + UUID.randomUUID(), new Respuesta<>(resp));
        return ev;
    }

    public static Evaluacion<Boolean> generarVF(String docente, String titulo, Date fecha, Random rnd) {
        int preguntas = 5 + rnd.nextInt(6);
        List<Pregunta<Boolean>> lista = new ArrayList<>();
        for (int i = 0; i < preguntas; i++) {
            boolean corr = rnd.nextBoolean();
            lista.add(new Pregunta<>("VF Pregunta " + (i+1), corr, 1.0));
        }
        Evaluacion<Boolean> ev = new Evaluacion<>(docente, titulo, fecha, lista, new CalificadorVF());
        // respuesta simple boolean (simulado)
        ev.registrarRespuesta("estudiante_sim_" + UUID.randomUUID(), new Respuesta<>(rnd.nextBoolean()));
        return ev;
    }

    public static Evaluacion<String> generarAbierta(String docente, String titulo, Date fecha, Random rnd) {
        int preguntas = 1 + rnd.nextInt(3); // pocas preguntas abiertas
        List<Pregunta<String>> lista = new ArrayList<>();
        for (int i = 0; i < preguntas; i++) {
            String clave = (i % 2 == 0) ? "importante" : "concepto";
            lista.add(new Pregunta<>("Abierta Pregunta " + (i+1), clave, 2.0)); // valen más
        }
        Evaluacion<String> ev = new Evaluacion<>(docente, titulo, fecha, lista, new CalificadorAbierta());
        // respuesta simulada: a veces contiene la palabra clave
        String respuesta = rnd.nextBoolean() ? "Esta respuesta contiene importante" : "Respuesta corta";
        ev.registrarRespuesta("estudiante_sim_" + UUID.randomUUID(), new Respuesta<>(respuesta));
        return ev;
    }
}
