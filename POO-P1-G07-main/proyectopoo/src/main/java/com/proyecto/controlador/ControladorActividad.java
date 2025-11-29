package com.proyecto.controlador;

import java.util.*;
import com.proyecto.modelo.*;
import com.proyecto.vista.*;

public class ControladorActividad {
    private ArrayList<Actividad> listaActividades;
    private int contadorIds;

    // Constructor
    public ControladorActividad() {
        listaActividades = new ArrayList<>();
        contadorIds = 0;
    }

    // Getter de la lista de actividades
    public ArrayList<Actividad> getList() {
        return listaActividades;
    }
    
    // Buscar actividad, por ID, en la lista de actividades 
    public Actividad buscarPorId(int idBuscado) {
        for (Actividad actividad : listaActividades) {
            if (actividad.getId() == idBuscado) {
                return actividad;
            }
        }
        return null;
    }

    // Menú Gestor de Actividades
    public void gestorActividades(Scanner sc, VistaActividad vista) {
        boolean irMenu = Boolean.valueOf("False");
        do {
            int opGestion = vista.menu(sc);
            switch (opGestion) {
                case 1:
                    int idIngresado;
                    do {
                        idIngresado = vista.mostrarActividades(sc, listaActividades);
                        if (idIngresado == 0) {
                        } else if (idIngresado > 0) {
                            System.out.println();
                            Actividad actividad = buscarPorId(idIngresado);
                            
                            if (actividad != null) {
                                ArrayList<Sesion> sesiones = actividad.getSesiones();
                                vista.verDetalles(sc, actividad, sesiones);
                            } else {
                                System.out.println("Error: No se encontró actividad con ID " + idIngresado);
                            }
                        } else {
                                System.out.println();
                                System.out.println("ID no válido. Intente denuevo...");
                                System.out.println();
                        }
                    } while (idIngresado != 0);
                    break;
                case 2:
                    int opCategoria = vista.categoria(sc);
                    switch (opCategoria) {
                        case 1:
                            vista.tipoAcademico(sc, this);
                            break;
                        case 2:
                            vista.tipoPersonal(sc, this); 
                            break;
                    }
                    break;
                case 3:
                    int idIngresado2;
                    System.out.println();
                    do {
                        idIngresado2 = vista.mostrarPendientes(sc, listaActividades);
                        if (idIngresado2 == 0) {
                        } else if (idIngresado2 > 0) {
                            System.out.println();
                            Actividad actividad = buscarPorId(idIngresado2);
                            
                            if (actividad != null) {
                                if (actividad.getAvance() != 100) {
                                    vista.registrarAvance(sc, actividad);
                                }
                            } else {
                                System.out.println("Error: No se encontró actividad con ID " + idIngresado2);
                            }
                        } else {
                            System.out.println();
                            System.out.println("ID no válido. Intente denuevo...");
                            System.out.println();
                        }
                    } while (idIngresado2 != 0);
                    break;
                case 4:
                    int idIngresado3;
                    System.out.println();
                    do {
                        idIngresado3 = vista.mostrarActividadesShr(sc, listaActividades);
                        if (idIngresado3 == 0) {
                        } else if (idIngresado3 > 0) {
                            System.out.println();
                            Actividad actividad = buscarPorId(idIngresado3);
                            
                            if (actividad != null) {
                                vista.eliminarActividad(sc, actividad, listaActividades);
                            } else {
                                System.out.println("Error: No se encontró actividad con ID " + idIngresado3);
                            }
                        } else {
                            System.out.println();
                            System.out.println("ID no válido. Intente denuevo...");
                            System.out.println();
                        }
                    } while (idIngresado3 != 0);
                    break;
                case 5:
                    System.out.println();
                    System.out.println("Regresando al menú principal...");
                    System.out.println();
                    irMenu = Boolean.valueOf("True");
                    break;
                default:
                    System.out.println();
                    System.out.println("Opción no válida. Ingresa un número del 1 al 6.");
                    System.out.println();
                    break;
            }
        } while (!irMenu);
    } 

    // Crear actividad académica
    public void crearActividadAc(String nombre, String descripcion, String fechaVencimiento, Prioridad prioridad, int minsEstimados, Tipo tipo, String asignatura) {
        Actividad actividad = new ActividadAcademica(nombre, descripcion, fechaVencimiento, prioridad, minsEstimados, tipo, asignatura);
        listaActividades.add(actividad);
        contadorIds++;
        actividad.setId(contadorIds);
    }
    
    // Crear actividad personal
    public void crearActividadPer(String nombre, String descripcion, String fechaVencimiento, Prioridad prioridad, int minsEstimados, Tipo tipo, String lugar) {
        Actividad actividad = new ActividadPersonal(nombre, descripcion, fechaVencimiento, prioridad, minsEstimados, tipo, lugar);
        listaActividades.add(actividad);
        contadorIds++;
        actividad.setId(contadorIds);
    }
}
