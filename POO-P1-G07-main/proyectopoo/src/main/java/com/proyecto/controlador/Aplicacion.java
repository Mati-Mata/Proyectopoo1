package com.proyecto.controlador;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import com.proyecto.modelo.*;
import com.proyecto.vista.*;

public abstract class Aplicacion {
    private static Scanner sc;
    private static VistaActividad vistaActividad;
    private static ControladorActividad contrActividad;
    private static VistaTecnica vistaTecnica;
    private static ControladorTecnica contrTecnica;
    private static ControladorHidratacion contrHidratacion;
    private static ControladorAccionSostenible contrAccionSostenible;
    private static VistaAccionSostenible vistaAccionSostenible;
    private static MenuPrincipal menu;
    private static int opcion;

    private static void crearMemoriaApp() {
        sc = new Scanner(System.in);
        vistaActividad = new VistaActividad();
        contrActividad = new ControladorActividad();
        vistaTecnica = new VistaTecnica();
        contrTecnica = new ControladorTecnica(contrActividad);
        contrHidratacion = new ControladorHidratacion(sc);
        contrAccionSostenible = new ControladorAccionSostenible(LocalDate.now());
        vistaAccionSostenible = new VistaAccionSostenible(sc, contrAccionSostenible);
        menu = new MenuPrincipal();
        opcion = 0;
    }

    // Inicializa la aplicación
    public static void inicializarApp() {
        crearMemoriaApp();

        // Actividad personal creada en lista
        contrActividad.crearActividadPer("Cita Médica", "Revisión resultados exámenes", "30/11/2025", Prioridad.ALTA, 30, Tipo.PERSONAL, "Hospital Ceibos IESS");
        
        // Proyecto creado en lista
        contrActividad.crearActividadAc("Proyecto POO", "Avance 2", "30/11/2025", Prioridad.ALTA, 250, Tipo.PROYECTO, "POO");
        contrActividad.buscarPorId(2).setAvance(70);
        Sesion pomodoro1 = new SesionPomodoro(4, "15/11/2025");
        contrActividad.buscarPorId(2).getSesiones().add(pomodoro1);
        Sesion pomodoro2 = new SesionPomodoro(3, "18/11/2025");
        contrActividad.buscarPorId(2).getSesiones().add(pomodoro2);
        

        // Tarea creada en lista
        contrActividad.crearActividadAc("Tarea #2", "Tarea de 45 problemas", "03/12/2025", Prioridad.MEDIA, 240, Tipo.TAREA, "CV");

        // Examen creado en lista
        contrActividad.crearActividadAc("Taller Sumativo", "TS Acumulativo", "10/12/2025", Prioridad.ALTA, 90, Tipo.EXAMEN, "AL");

        // Registros de ingesta de agua en lista
        contrHidratacion.registrarIngesta(LocalTime.of(16,00), 400);
        contrHidratacion.registrarIngesta(LocalTime.of(19,45),350 );

        // Registros de acciones sostenibles
        contrAccionSostenible.registrarAccionSostenible(
        LocalDate.of(2025, 11, 23),
        1,
        "Uso de transporte público",
        10
        );

contrAccionSostenible.registrarAccionSostenible(
        LocalDate.of(2025, 11, 24),
        2,
        "Reciclar plástico",
        8
);

        // Inicializa el Menú Principal
        do {
            menu.mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (opcion) {
                case 1:
                    contrActividad.gestorActividades(sc, vistaActividad);
                    break;
                case 2:
                    contrTecnica.tecnicasEnfoque(sc, vistaTecnica);
                    break;
                case 3:
                    contrHidratacion.iniciarHidratacion();                
                    break;
            
                case 4:
                    vistaAccionSostenible.mostrar();
                    break;
                    
                case 5:
                    ControladorJuego controladorJuego = new ControladorJuego(sc);
                    controladorJuego.jugar();
                    break;

                case 6:
                    System.out.println();
                    System.out.println("Gracias por usar nuestra aplicación :)");
                    break;
                default:
                    System.out.println();
                    System.out.println("Opción no válida. Ingresa un número del 1 al 6.");
                    System.out.println();
                    break;
            }
        } while (opcion!=6); 

        sc.close();
    }
}
