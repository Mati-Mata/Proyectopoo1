package com.proyecto.vista;

import java.util.ArrayList;
import java.util.Scanner;

import com.proyecto.controlador.ControladorActividad;
import com.proyecto.modelo.*;

public class VistaActividad {
    
    // Imprime menú principal del gestor de actividades
    public int menu(Scanner sc) {
        System.out.println("------------------------------------------------------");
        System.out.println("--------------- GESTIóN DE ACTIVIDADES ---------------");
        System.out.println("------------------------------------------------------");
        System.out.println("1. Visualizar actividades");
        System.out.println("2. Crear actividad");
        System.out.println("3. Registrar avance de actividad");
        System.out.println("4. Eliminar actividad");
        System.out.println("5. Volver al menú");
        System.out.println();
        System.out.print("Ingrese su opción (1 - 5): ");
        int opGestion = sc.nextInt();
        sc.nextLine();
        
        return opGestion;
    }
    
    // Imprime las categorías disponibles de las actividades
    public int categoria(Scanner sc) {
        int opCategoria = 0;
        do {
            System.out.println();
            System.out.println("----------------- PASO 1: CATEGORíA ------------------");
            System.out.println("1. ACADÉMICA (Tarea, Proyecto, Examen)");
            System.out.println("2. PERSONAL (Ejercicio, Cita Médica, Hobbies)");
            System.out.println();
            System.out.print("Ingrese su opción (1 o 2): ");
            opCategoria = sc.nextInt();
            sc.nextLine();

            if (opCategoria!=1 & opCategoria!=2) {
                System.out.println("Opción no válida. Intente denuevo...");
            }            
        } while (opCategoria!=1 & opCategoria!=2);
        return opCategoria;
    }
    
    // Imprime los tipos de actividades académicas disponibles
    public void tipoAcademico(Scanner sc, ControladorActividad controlador) {
        int opTipo = 0;
        while (opTipo!=1 && opTipo!=2 && opTipo!=3) {
            System.out.println();
            System.out.println("-------------------- PASO 2: TIPO --------------------");
            System.out.println("1. TAREA");
            System.out.println("2. PROYECTO");
            System.out.println("3. EXAMEN");
            System.out.println();
            System.out.print("Ingrese su opción (1 - 3): ");
            opTipo = sc.nextInt();
            sc.nextLine();

            if (opTipo!=1 && opTipo!=2 && opTipo!=3) {
                System.out.println();
                System.out.println("Opción no válida. Intente denuevo...");
                System.out.println();
            }
        }
        
        switch (opTipo) {
            case 1:
                System.out.println("Ha seleccionado: TAREA");
                break;
            case 2:
                System.out.println("Ha seleccionado: PROYECTO");
                break;
            case 3:
                System.out.println("Ha seleccionado: EXAMEN");
                break;
        }
        this.detallesAc(sc, opTipo, controlador);
    }

    // Imprime que se ha seleccionado la actividad de tipo PERSONAL
    public void tipoPersonal(Scanner sc, ControladorActividad controlador) {
        System.out.println();
        System.out.println("-------------------- PASO 2: TIPO --------------------");
        System.out.println("Ha seleccionado: PERSONAL");
        this.detallesPer(sc, controlador);
    }

    // Pide los datos de la actividad académica a crear
    public void detallesAc(Scanner sc, int opTipo, ControladorActividad controlador) {
        System.out.println();
        System.out.println("------------------ PASO 3: DETALLES ------------------");
        switch (opTipo) {
            case 1:
                System.out.print("Ingrese el nombre de la tarea: ");
                break;
            case 2:
                System.out.print("Ingrese el nombre del proyecto: ");
                break;
            case 3:
                System.out.print("Ingrese el nombre del examen: ");
                break;
        }
        String nombre = sc.nextLine();
        System.out.print("Ingrese la descripción: ");
        String descripcion = sc.nextLine();
        System.out.print("Ingrese la asignatura: ");
        String asignatura = sc.nextLine();
        System.out.print("Ingrese la fecha de vencimiento (DD/MM/AAAA): ");
        String fechaVencimiento = sc.nextLine();
        System.out.print("Ingrese la prioridad (Escriba 'BAJA', 'MEDIA' o 'ALTA'): ");
        Prioridad prioridad = Prioridad.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Ingrese el tiempo estimado (en minutos): ");
        int minsEstimados = sc.nextInt();
        sc.nextLine();
        System.out.println();
        System.out.println("-------------------------------------");
        switch (opTipo) {
            case 1:
                controlador.crearActividadAc(nombre, descripcion, fechaVencimiento, prioridad, minsEstimados, Tipo.TAREA, asignatura);
                System.out.println("TAREA '" + nombre + "' creada con éxito.");
                break;
            case 2:
                controlador.crearActividadAc(nombre, descripcion, fechaVencimiento, prioridad, minsEstimados, Tipo.PROYECTO, asignatura);
                System.out.println("PROYECTO '" + nombre + "' creado con éxito.");
                break;
            case 3:
                controlador.crearActividadAc(nombre, descripcion, fechaVencimiento, prioridad, minsEstimados, Tipo.EXAMEN, asignatura);
                System.out.println("EXAMEN '" + nombre + "' creado con éxito.");
                break;
        }
        System.out.println("-------------------------------------");
        System.out.println();
        System.out.println("Presione [ENTER] para volver al submenú...");
        sc.nextLine();
    }
    
    // Pide los datos de la actividad personal a crear
    public void detallesPer(Scanner sc, ControladorActividad controlador) {
        System.out.println();
        System.out.println("PASO 3: DETALLES");
        System.out.print("Ingrese el nombre de la actividad: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese la descripción: ");
        String descripcion = sc.nextLine();
        System.out.print("Ingrese la fecha de vencimiento (DD/MM/AAAA): ");
        String fechaVencimiento = sc.nextLine();
        System.out.print("Ingrese la prioridad (Escriba 'BAJA', 'MEDIA' o 'ALTA'): ");
        Prioridad prioridad = Prioridad.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Ingrese el tiempo estimado (en minutos): ");
        int minsEstimados = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese el lugar (opcional): ");
        String lugar = sc.nextLine();
        
        controlador.crearActividadPer(nombre, descripcion, fechaVencimiento, prioridad, minsEstimados, Tipo.PERSONAL, lugar);

        System.out.println();
        System.out.println("-------------------------------------");
        System.out.println("ACTIVIDAD PERSONAL '" + nombre + "' creada con éxito.");
        System.out.println("-------------------------------------");
        System.out.println();
        System.out.println("Presione [ENTER] para volver al submenú...");
        sc.nextLine();
    }
    
    // Muestra la lista de todas las actividades
    public int mostrarActividades(Scanner sc, ArrayList<Actividad> lista) {
        System.out.println();
        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.println("------------------------------------ LISTADO DE ACTIVIDADES -------------------------------------");
        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.println();
        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.printf("|  %-4s|    %-8s|              %-20s|  %-13s|  %-11s|  %-8s|%n", "ID", "TIPO", "NOMBRE", "VENCIMIENTO", "PRIORIDAD", "AVANCE");
        System.out.println("-------------------------------------------------------------------------------------------------");
        for (Actividad actividad : lista) {
            System.out.printf("|  %-4s|  %-10s| %-33s|   %-12s|    %-9s|    %-6s|%n", actividad.getId(), actividad.getTipo(), actividad.getNombre(), actividad.getFechaVencimiento(), actividad.getPrioridad(), actividad.getAvance() + "%");
        }
        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.print("Ingrese el ID para ver detalles de la actividad (o '0' para volver): ");
        int idIngresado = sc.nextInt();
        sc.nextLine();
        System.out.println();
        System.out.print("Regresando al submenú...");
        System.out.println();
        System.out.println();
        return idIngresado;
    }

    // Mostrar los detalles específicos de cada actividad (incluídas las sesiones de enfoque destinadas a ella)
    public void verDetalles(Scanner sc, Actividad actividad, ArrayList<Sesion> sesiones) {
        System.out.println("=====================================================");
        System.out.println("               DETALLES " + actividad.getTipo() + " (ID " + actividad.getId() + ")");
        System.out.println("=====================================================");
        System.out.println(" Nombre: " + actividad.getNombre());
        System.out.println(" Tipo: " + actividad.getTipo());
        if (actividad.getTipo()==Tipo.PERSONAL) {
            ActividadPersonal actividadPer = (ActividadPersonal) actividad;
            System.out.println(" Lugar: " + actividadPer.getLugar());
        } else {
            ActividadAcademica actividadAc = (ActividadAcademica) actividad;
            System.out.println(" Asignatura: " + actividadAc.getAsignatura());
        }
        System.out.println(" Prioridad: " + actividad.getPrioridad());
        if (actividad.getAvance()==100) {
            System.out.println(" Estado: Terminada");
        } else {
            System.out.println(" Estado: En Curso");
        }
        System.out.println(" Fecha Límite: " + actividad.getFechaVencimiento());
        System.out.println(" Tiempo Estimado Total: " + actividad.getMinsEstimados() + " minutos");
        System.out.println(" Avance Actual: " + actividad.getAvance() + "%");
        System.out.println();

        System.out.println("------------------------------------------------------");
        System.out.println("---------- HISTORIAL DE GESTIóN DEL TIEMPO -----------");
        System.out.println("------------------------------------------------------");
        System.out.println();
        System.out.println("------------------------------------------------------");
        System.out.printf("| %-13s| %-17s|  %-16s|%n", "FECHA SESIóN", "TéCNICA APLICADA", "DURACCIóN (min)");
        System.out.println("------------------------------------------------------");
        for (Sesion sesion : sesiones) {
            System.out.printf("|  %-12s|     %-13s|        %-10s|%n", sesion.getFecha(), sesion.getNombre(), sesion.getDuracion());
        }
        System.out.println("------------------------------------------------------");
        
        System.out.println();
        System.out.print("Presione [ENTER] para volver a la lista... ");
        sc.nextLine();
    }

    // Mostrar actividades pendientes
    public int mostrarPendientes(Scanner sc, ArrayList<Actividad> lista) {
        System.out.println("-------------------------------------------------------------------");
        System.out.println("----------------------- REGISTRAR AVANCES -------------------------");
        System.out.println("-------------------------------------------------------------------");
        System.out.println();
        System.out.println("--------------------- ACTIVIDADES PENDIENTES ----------------------");
        System.out.println();
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("|  %-4s|    %-8s|              %-20s|  %-8s|%n", "ID", "TIPO", "NOMBRE", "AVANCE");
        System.out.println("-------------------------------------------------------------------");
        for (Actividad actividad : lista) {
            if (actividad.getAvance()!=100) {
                System.out.printf("|  %-4s|  %-10s| %-33s|    %-6s|%n", actividad.getId(), actividad.getTipo(), actividad.getNombre(), actividad.getAvance() + "%");
            }
        }
        System.out.println("-------------------------------------------------------------------");
        System.out.print("Ingrese el ID de la actividad a actualizar (o '0' para volver): ");
        int idIngresado = sc.nextInt();
        sc.nextLine();
        System.out.println();
        return idIngresado;
    }

    // Modificar el porcentaje de avance de una actividad
    public void registrarAvance(Scanner sc, Actividad actividad) {
        System.out.println("Ha seleccionado: " + actividad.getTipo() + " '" + actividad.getNombre() + "'.");
        System.out.println("Avance actual: " + actividad.getAvance() + "%");
        System.out.println();
        System.out.print("Ingrese el nuevo porcentaje de avance (0 - 100): ");
        int nuevoAvance = sc.nextInt();
        sc.nextLine();
        System.out.println();
        String decision;
        do {
            System.out.print("¿Confirma que el nuevo avance para " + actividad.getTipo() + " ID " + actividad.getId() + " es " + nuevoAvance + "%? (S/N): ");
            decision = sc.nextLine().toUpperCase();
            System.out.println();
            System.out.println("----------------------------------------------------------");
            switch (decision) {
                case "S":
                    actividad.setAvance(nuevoAvance);
                    System.out.println("Se ha modificado el avance de " + actividad.getTipo() + " ID " + actividad.getId() + " a " + nuevoAvance + "%");
                    break;
                case "N":
                    System.out.println("------------------- Operación cancelada ------------------");
                    break;
                default:
                    System.out.println("Opción no válida. Intente denuevo...");
                    break;
            }
            System.out.println("----------------------------------------------------------");
            System.out.println();
        } while (!decision.equals("S") && !decision.equals("N"));
        System.out.println();
        System.out.print("Presione [ENTER] para volver a la lista... ");
        sc.nextLine();
        System.out.println();
    }

    // Lista de actividades en el apartado "Eliminar actividades"
    public int mostrarActividadesShr(Scanner sc, ArrayList<Actividad> lista) {
        System.out.println("-------------------------------------------------------------------");
        System.out.println("---------------------- ELIMINAR ACTIVIDADES -----------------------");
        System.out.println("-------------------------------------------------------------------");
        System.out.println();
        System.out.println("---------------------- LISTA DE ACTIVIDADES -----------------------");
        System.out.println();
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("|   %-5s|      %-10s|                %-23s|%n", "ID", "TIPO", "NOMBRE");
        System.out.println("-------------------------------------------------------------------");
        for (Actividad actividad : lista) {
            System.out.printf("|   %-5s|     %-11s|  %-37s|%n", actividad.getId(), actividad.getTipo(), actividad.getNombre());
        }
        System.out.println("-------------------------------------------------------------------");
        System.out.print("Ingrese el ID de la actividad a eliminar (o '0' para volver): ");
        int idIngresado = sc.nextInt();
        sc.nextLine();
        System.out.println();
        return idIngresado;
    }
    
    // Elimina la actividad seleccionada
    public void eliminarActividad(Scanner sc, Actividad actividad, ArrayList<Actividad> lista) {
        System.out.println("Ha seleccionado: " + actividad.getTipo() + " '" + actividad.getNombre() + "'.");
        System.out.println();
        String decision;
        do {
            System.out.print("¿Está seguro de que desea eliminar PERMANENTEMENTE esta actividad? (S/N): ");
            decision = sc.nextLine().toUpperCase();
            System.out.println();
            System.out.println("----------------------------------------------------------");
            switch (decision) {
                case "S":
                    System.out.println("Se ha eliminado exitosamente la actividad " + actividad.getTipo() + " ID " + actividad.getId());
                    lista.remove(actividad);
                    break;
                case "N":
                    System.out.println("------------------- Operación cancelada ------------------");
                    break;
                default:
                    System.out.println("Opción no válida. Intente denuevo...");
                    break;
            }
            System.out.println("----------------------------------------------------------");
            System.out.println();
        } while (!decision.equals("S") && !decision.equals("N"));
        System.out.println();
        System.out.print("Presione [ENTER] para volver a la lista... ");
        sc.nextLine();
        System.out.println();
    }
}
