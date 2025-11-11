package edu.unilibertad.evaluaciones;

import edu.unilibertad.evaluaciones.model.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase que coordina el almacenamiento, la cola FIFO de corrección,
 * la detección de duplicados y la generación de reportes.
 *
 * Estructuras principales:
 *  - HashMap<String, Evaluacion<?>> evaluacionesById  => O(1) acceso por id
 *  - HashSet<String> huellas                           => O(1) detección duplicados
 *  - Queue<Evaluacion<?>> colaCorreccion (LinkedList) => O(1) encolar/desencolar
 *  - Map<String, Double> resultados                   => O(1) guardar puntajes
 */
public class SistemaEvaluaciones {
    private final Map<String, Evaluacion<?>> evaluacionesById;
    private final Set<String> huellas; // huella = docente|titulo|fecha
    private final Queue<Evaluacion<?>> colaCorreccion;
    private final Map<String, Double> resultados; // id -> puntaje promedio (o único)

    public SistemaEvaluaciones() {
        this.evaluacionesById = new HashMap<>();
        this.huellas = new HashSet<>();
        this.colaCorreccion = new LinkedList<>(); // implementa Queue
        this.resultados = new HashMap<>();
    }

    /**
     * Registrar una evaluación: verifica duplicados por huella y, si no existe, la guarda
     * y la pone en la cola FIFO para corrección.
     *
     * Complejidad: O(1) promedio (contains/add en HashSet + put en HashMap + add en LinkedList).
     */
    public <T> boolean registrarEvaluacion(Evaluacion<T> evaluacion) {
        String huella = generarHuella(evaluacion);
        if (huellas.contains(huella)) {
            // Ya existe semánticamente -> no registrar
            return false;
        }
        huellas.add(huella);
        evaluacionesById.put(evaluacion.getId(), evaluacion);
        colaCorreccion.add(evaluacion); // FIFO
        return true;
    }

    private <T> String generarHuella(Evaluacion<T> ev) {
        // Composición simple: docente|titulo|fechaEnMillis
        long f = ev.getFechaCreacion().getTime();
        return ev.getDocenteId() + "|" + ev.getTitulo() + "|" + f;
    }

    /**
     * Procesa la cola hasta vaciarla: para cada evaluación se aplicará su calificador
     * y se guardará el puntaje en resultados.
     *
     * Complejidad total: O(n * m) donde n = #evaluaciones, m = preguntas promedio por evaluación.
     */
    public void procesarColaCorreccion() {
        while (!colaCorreccion.isEmpty()) {
            Evaluacion<?> ev = colaCorreccion.poll(); // O(1)
            double puntajePromedio = ev.calificarYGuardarResultados(resultados);
            // también podemos actualizar la evaluación con su puntaje global
            System.out.printf("Corregida ID=%s | titulo=%s | puntaje=%.2f%n", ev.getId(), ev.getTitulo(), puntajePromedio);
        }
    }

    /**
     * Genera reporte ordenado por puntaje (descendente) y lo despliega por consola.
     * Si topN > 0 muestra solo los primeros.
     *
     * Complejidad: O(n log n) por sorting.
     */

    public void generarReporteSimple() {
        // Creamos una lista MUTABLE para poder ordenarla
        List<EvaluacionConPuntaje> lista = new ArrayList<>(
                resultados.entrySet().stream()
                        .filter(e -> evaluacionesById.containsKey(e.getKey()))
                        .map(e -> new EvaluacionConPuntaje(evaluacionesById.get(e.getKey()), e.getValue()))
                        .toList()
        );

        // Ordenar por puntaje descendente
        lista.sort(Comparator.comparingDouble(EvaluacionConPuntaje::getPuntaje).reversed());

        System.out.println("\n--- REPORTE FINAL ---");
        if (lista.isEmpty()) {
            System.out.println("No hay resultados aún. Procesa la cola de corrección primero.");
            return;
        }

        int contador = 1;
        for (EvaluacionConPuntaje e : lista) {
            System.out.println(contador + ". ID: " + e.getEvaluacion().getId());
            System.out.println("   Título: " + e.getEvaluacion().getTitulo());
            System.out.println("   Docente: " + e.getEvaluacion().getDocenteId());
            System.out.println("   Puntaje: " + e.getPuntaje());
            System.out.println("----------------------------------");
            contador++;
            if (contador > 20) break; // solo mostrar primeros 20
        }
        System.out.println("Total evaluaciones en reporte: " + lista.size());
    }



    /**
     * Helper para exportar CSV si quieres:
     */
    public void exportarReporteCSV(String filepath) {
        // Implementación opcional: crear un CSV con id,titulo,docente,puntaje
        // No la incluyo por brevedad, pero es trivial usando FileWriter y el map resultados.
    }

    // Clase interna de ayuda para el reporte
    private static class EvaluacionConPuntaje {
        private final Evaluacion<?> evaluacion;
        private final double puntaje;
        public EvaluacionConPuntaje(Evaluacion<?> e, double p) { this.evaluacion = e; this.puntaje = p; }
        public Evaluacion<?> getEvaluacion() { return evaluacion; }
        public double getPuntaje() { return puntaje; }
    }
}
