package com.proyecto.vista;

import com.proyecto.controlador.ControladorAccionSostenible;
import com.proyecto.modelo.AccionSostenible;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Vista de consola para gestionar Acciones Sostenibles sobre un RegistroSostenibilidad.
 */
public class VistaAccionSostenible {

    private final Scanner scanner;                        // Scanner compartido (inyectado)
    private ControladorAccionSostenible controlador;      // Controlador inyectado o creado, pero sin Scanner



    /**
     * Crea la vista usando el Scanner compartido y un controlador existente.
     * @param scanner Scanner compartido creado por la aplicación (no null).
     * @param controlador Controlador ya construido (no null).
     */
    public VistaAccionSostenible(Scanner scanner, ControladorAccionSostenible controlador) {
        if (scanner == null) throw new IllegalArgumentException("scanner no puede ser null");
        if (controlador == null) throw new IllegalArgumentException("controlador no puede ser null");
        this.scanner = scanner;
        this.controlador = controlador;
    }

    /**
     * Crea la vista usando el Scanner compartido y un controlador por defecto
     * para la fecha de HOY.
     */
    public VistaAccionSostenible(Scanner scanner) {
        if (scanner == null) throw new IllegalArgumentException("scanner no puede ser null");
        this.scanner = scanner;
        this.controlador = new ControladorAccionSostenible(LocalDate.now());
    }

    // ----------------------------------------------------
    // Bucle principal
    // ----------------------------------------------------

    public void mostrar() {
        int opcion;
        do {
            imprimirEncabezado();
            imprimirMenu();
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1 -> cambiarFechaRegistro();
                case 2 -> crearYAgregarAccion();
                case 3 -> listarAcciones();
                case 4 -> actualizarDescripcion();
                case 5 -> actualizarPuntos();
                case 6 -> eliminarAccion();
                case 7 -> limpiarRegistro();
                case 8 -> mostrarResumen();
                case 0 -> System.out.println("Volviendo al menú anterior...");
                default -> System.out.println("Opción inválida. Intenta de nuevo.");
            }

            if (opcion != 0) {
                pausar();
            }
        } while (opcion != 0);
    }

    // ----------------------------------------------------
    // Opciones de menú
    // ----------------------------------------------------

    private void cambiarFechaRegistro() {
        System.out.println("\n== Cambiar Fecha del Registro ==");
        LocalDate fecha = leerFecha("Ingresa la fecha (YYYY-MM-DD): ");
        this.controlador = new ControladorAccionSostenible(fecha);
        System.out.println("Registro cambiado a: " + fecha);
    }

    private void crearYAgregarAccion() {
        System.out.println("\n== Agregar Acción Sostenible ==");
        int id = leerEntero("ID de la acción: ");
        String desc = leerLinea("Descripción: ");
        int puntos = leerEnteroNoNegativo("Puntos (>=0): ");

        try {
            AccionSostenible a = controlador.crearYAgregarAccion(id, desc, puntos);
            System.out.println("Acción agregada: " + a);
            mostrarResumen();
        } catch (IllegalArgumentException ex) {
            System.out.println("No se pudo crear la acción: " + ex.getMessage());
        }
    }

    private void listarAcciones() {
        System.out.println("\n== Acciones del día ==");
        List<AccionSostenible> acciones = controlador.listarAcciones();
        if (acciones.isEmpty()) {
            System.out.println("No hay acciones registradas.");
            return;
        }
        acciones.forEach(a ->
                System.out.println(" - [id=" + a.getId() + "] " + a.getDescripcion()
                        + " (puntos: " + a.getPuntos() + ")"));
        System.out.println("Puntos acumulados: " + controlador.getPuntosAcumulados());
    }

    private void actualizarDescripcion() {
        System.out.println("\n== Actualizar Descripción ==");
        int id = leerEntero("ID a actualizar: ");

        Optional<AccionSostenible> existente = controlador.buscarPorId(id);
        if (existente.isEmpty()) {
            System.out.println("No se encontró una acción con id " + id);
            return;
        }
        System.out.println("Actual: " + existente.get().getDescripcion());
        String nueva = leerLinea("Nueva descripción: ");
        boolean ok = controlador.actualizarDescripcion(id, nueva);
        System.out.println(ok ? "Descripción actualizada." : "No se pudo actualizar.");
    }

    private void actualizarPuntos() {
        System.out.println("\n== Actualizar Puntos ==");
        int id = leerEntero("ID a actualizar: ");

        Optional<AccionSostenible> existente = controlador.buscarPorId(id);
        if (existente.isEmpty()) {
            System.out.println("No se encontró una acción con id " + id);
            return;
        }
        System.out.println("Actual: " + existente.get().getPuntos() + " puntos");
        int nuevos = leerEnteroNoNegativo("Nuevos puntos (>=0): ");
        boolean ok = controlador.actualizarPuntos(id, nuevos);
        System.out.println(ok ? "Puntos actualizados." : "No se pudo actualizar.");
        mostrarResumen();
    }

    private void eliminarAccion() {
        System.out.println("\n== Eliminar Acción ==");
        int id = leerEntero("ID a eliminar: ");
        boolean ok = controlador.eliminarAccionPorId(id);
        System.out.println(ok ? "Acción eliminada." : "No se encontró esa acción.");
        mostrarResumen();
    }

    private void limpiarRegistro() {
        System.out.println("\n== Limpiar Registro (día actual) ==");
        controlador.limpiarRegistro();
        System.out.println("Registro limpio. Puntos: " + controlador.getPuntosAcumulados());
    }

    private void mostrarResumen() {
        System.out.println("\n== Resumen ==");
        System.out.println(controlador.resumenDelDia());
    }

    // ----------------------------------------------------
    // Utilidades de entrada/salida
    // ----------------------------------------------------

    private void imprimirEncabezado() {
        System.out.println("\n========================================");
        System.out.println("   ACCIONES SOSTENIBLES - REGISTRO DÍA  ");
        System.out.println("========================================");
    }

    private void imprimirMenu() {
        System.out.println("""
                [1] Cambiar fecha del registro
                [2] Agregar acción
                [3] Listar acciones
                [4] Actualizar descripción
                [5] Actualizar puntos
                [6] Eliminar acción
                [7] Limpiar registro
                [8] Ver resumen del día
                [0] Volver
                """);
    }

    private int leerEntero(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException | InputMismatchException e) {
                System.out.println("Valor inválido. Ingresa un número entero.");
            }
        }
    }

    private int leerEnteroNoNegativo(String prompt) {
        int v;
        do {
            v = leerEntero(prompt);
            if (v < 0) System.out.println("Debe ser >= 0.");
        } while (v < 0);
        return v;
    }

    private String leerLinea(String prompt) {
        System.out.print(prompt);
        String s = scanner.nextLine();
        while (s == null || s.trim().isEmpty()) {
            System.out.print("No puede estar vacío. " + prompt);
            s = scanner.nextLine();
        }
        return s.trim();
    }

    private LocalDate leerFecha(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = scanner.nextLine().trim();
                return LocalDate.parse(s);
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Usa YYYY-MM-DD.");
            }
        }
    }

    private void pausar() {
        System.out.print("\nPresiona ENTER para continuar...");
        scanner.nextLine();
        System.out.println();
    }
}
