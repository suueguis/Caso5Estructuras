package edu.unilibertad.evaluaciones.model;

import edu.unilibertad.evaluaciones.calificador.Calificador;

import java.util.*;

/**
 * Evaluacion genérica: T es el tipo de la respuesta por pregunta.
 * - id: identificador único (UUID)
 * - docenteId, titulo, fechaCreacion
 * - lista de preguntas (cada pregunta tiene su propio tipo T)
 * - calificador: strategy para calcular puntaje
 *
 * Se incluye un método calificarYGuardarResultados que calcula el puntaje por cada "estudiante"
 * para esta evaluacion. En la simulación cada evaluacion tiene una o varias respuestas generadas aleatoriamente.
 */
public class Evaluacion<T> {
    private final String id;
    private final String docenteId;
    private final String titulo;
    private final Date fechaCreacion;
    private final List<Pregunta<T>> preguntas;
    private final Calificador<T> calificador;
    // Map estudianteId -> Respuesta (simulación simple: para cada evaluación hay una única "respuesta" por estudiante)
    private final Map<String, Respuesta<T>> respuestasPorEstudiante;

    public Evaluacion(String docenteId, String titulo, Date fechaCreacion,
                      List<Pregunta<T>> preguntas, Calificador<T> calificador) {
        this.id = UUID.randomUUID().toString();
        this.docenteId = docenteId;
        this.titulo = titulo;
        this.fechaCreacion = fechaCreacion;
        this.preguntas = preguntas;
        this.calificador = calificador;
        this.respuestasPorEstudiante = new HashMap<>();
    }

    public String getId() { return id; }
    public String getDocenteId() { return docenteId; }
    public String getTitulo() { return titulo; }
    public Date getFechaCreacion() { return fechaCreacion; }
    public List<Pregunta<T>> getPreguntas() { return preguntas; }

    public void registrarRespuesta(String estudianteId, Respuesta<T> resp) {
        respuestasPorEstudiante.put(estudianteId, resp);
    }

    /**
     * Califica todas las respuestas registradas para esta evaluación y guarda en resultados el puntaje promedio.
     * Retorna el puntaje promedio.
     */
    public double calificarYGuardarResultados(Map<String, Double> resultadosGlobal) {
        if (respuestasPorEstudiante.isEmpty()) {
            // Sin estudiantes -> puntaje 0
            resultadosGlobal.put(this.id, 0.0);
            return 0.0;
        }
        double suma = 0.0;
        int count = 0;
        for (Map.Entry<String, Respuesta<T>> e : respuestasPorEstudiante.entrySet()) {
            double punt = calificador.calificar(this, e.getValue());
            resultadosGlobal.put(this.id + "|" + e.getKey(), punt); // si quieres guardar por estudiante
            suma += punt;
            count++;
        }
        double promedio = suma / count;
        resultadosGlobal.put(this.id, promedio); // guardamos promedio por evaluación
        return promedio;
    }
}
