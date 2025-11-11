package edu.unilibertad.evaluaciones;

import edu.unilibertad.evaluaciones.model.*;
import edu.unilibertad.evaluaciones.calificador.*;

import java.util.*;

/**
 * Menú interactivo para el sistema de evaluaciones automatizadas.
 * Cumple con los requisitos del caso y usa estructuras eficientes.
 */
public class Main {

    private static final SistemaEvaluaciones sistema = new SistemaEvaluaciones();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Selecciona una opción: ");
            switch (opcion) {
                case 1 -> crearEvaluacion();
                case 2 -> registrarEvaluacionesSimuladas();
                case 3 -> sistema.procesarColaCorreccion();
                case 4 -> sistema.generarReporteSimple();
                case 5 -> System.out.println("Saliendo del sistema... 👋");
                default -> System.out.println("Opción no válida, intenta otra vez.");
            }
        } while (opcion != 5);
    }

    private static void mostrarMenu() {
        System.out.println("\n========= MENÚ PRINCIPAL =========");
        System.out.println("1. Crear evaluación personalizada (docente crea)");
        System.out.println("2. Registrar evaluaciones simuladas (5000 evaluaciones)");
        System.out.println("3. Procesar cola de corrección (FIFO)");
        System.out.println("4. Generar reporte de resultados ordenado");
        System.out.println("5. Salir");
        System.out.println("==================================");
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Por favor ingresa un número: ");
        }
        return sc.nextInt();
    }

    private static void crearEvaluacion() {
        sc.nextLine(); // limpiar buffer
        System.out.println("\n--- CREAR NUEVA EVALUACIÓN ---");
        System.out.print("Docente: ");
        String docente = sc.nextLine();
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        Date fecha = new Date();

        System.out.println("Tipo de evaluación:");
        System.out.println("1. Opción múltiple");
        System.out.println("2. Verdadero/Falso");
        System.out.println("3. Preguntas abiertas");
        int tipo = leerEntero("Selecciona tipo: ");

        Evaluacion<?> ev;
        if (tipo == 1) ev = GeneradorEvaluaciones.generarOM(docente, titulo, fecha, new Random());
        else if (tipo == 2) ev = GeneradorEvaluaciones.generarVF(docente, titulo, fecha, new Random());
        else ev = GeneradorEvaluaciones.generarAbierta(docente, titulo, fecha, new Random());

        sistema.registrarEvaluacion(ev);
        System.out.println("✅ Evaluación creada y añadida a la cola de corrección.");
    }

    private static void registrarEvaluacionesSimuladas() {
        System.out.println("\nGenerando 5000 evaluaciones simuladas...");
        Random rnd = new Random();
        for (int i = 0; i < 5000; i++) {
            int tipo = rnd.nextInt(3);
            String docente = "doc_" + (rnd.nextInt(200) + 1);
            String titulo = "Evaluacion_" + (rnd.nextInt(2000) + 1);
            Date fecha = new Date(System.currentTimeMillis() - rnd.nextInt(1000_000_000));
            if (tipo == 0)
                sistema.registrarEvaluacion(GeneradorEvaluaciones.generarOM(docente, titulo, fecha, rnd));
            else if (tipo == 1)
                sistema.registrarEvaluacion(GeneradorEvaluaciones.generarVF(docente, titulo, fecha, rnd));
            else
                sistema.registrarEvaluacion(GeneradorEvaluaciones.generarAbierta(docente, titulo, fecha, rnd));
        }
        System.out.println("✅ 5000 evaluaciones registradas correctamente.");
    }
}
