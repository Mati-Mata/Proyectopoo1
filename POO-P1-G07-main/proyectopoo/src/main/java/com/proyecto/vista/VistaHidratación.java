package com.proyecto.vista;

import com.proyecto.controlador.ControladorHidratacion;

import java.time.LocalTime;
import java.util.Scanner;

public class VistaHidratación {
    //
    private Scanner sc;

    
    //objeto tipo controlador
    //Crear un objeto tipo Controlador para que la clase Vista lo use 
    ControladorHidratacion controlador;

    //constructor
    public VistaHidratación( ControladorHidratacion controlador , Scanner sc) {
        this.controlador = controlador;
        this.sc=sc;
    }
    //Interface del menú
    public void mostrarMenu(){
        System.out.println("\n1. Registrar Ingesta de Agua: ");
        System.out.println("2. Establecer meta diaria:" );
        System.out.println("3. Ver progreso diaria y meta: ");
        System.out.println("4. Volver al menu principal: ");
    }
    //OPCION 1
    //mostrar el registro de ingesta de agua
    //Como en la clase Vista no se puede crear un obj de tipo Scanner, lo enviamos como parámetro
    public void opcion1(Scanner sc){
        System.out.println("\n****REGISTRAR INGESTA DE AGUA****");
        System.out.print("Ingrese la cantidad de agua que ha tomado (en mililitros): ");
        double cantidadMl=sc.nextDouble();

        controlador.registrarIngesta(LocalTime.now(), cantidadMl);
        System.out.println("Se ha añadido con exito! "+cantidadMl+" ml");
        System.out.println("\n****PROGRESO RAPIDO****");
        System.out.println("Meta Diaria: "+controlador.getMetaDiaria());
        System.out.println("Acumulado hoy: "+controlador.cantidadTotal()+" ml (Antes era "+ controlador.cantidadParcial()+" ml)");
        System.out.println("Progreso: "+controlador.progreso());
        System.out.println("Presione ENTER para continuar");
        sc.nextLine(); //limpiar el buffer
        sc.nextLine(); //el programa continuará cuando el usuario presione enter
    }
    //OPCION 2 
    //mostrar establecer meta diaria
    //Como en la clase Vista no se puede crear un obj de tipo Scanner, lo enviamos como parámetro
    public void opcion2(Scanner sc){
        System.out.println("\n****ESTABLECER META DIARIA DE HIDRATACION****");
        System.out.println("Meta diaria actual: "+controlador.getMetaDiaria());
        System.out.print("Ingrese la nueva meta diaria de hidratación (en mililitros): ");
        double cantidadMl=sc.nextDouble();

        System.out.print("¿Confirma que la nueva meta diaria es "+cantidadMl+"? (S/N): ");
        char confirmacion = sc.next().charAt(0);        
        if(controlador.confirmar(confirmacion, cantidadMl)){
            System.out.println("Meta diaria de hidratación actualizada a "+cantidadMl +"con éxito");
            System.out.println("\n****PROGRESO ACTUALIZADO*****");
            System.out.println("Acumulado Hoy: "+controlador.cantidadTotal());
            System.out.println("Nueva Meta: "+controlador.getMetaDiaria());
            System.out.println("Progreso: "+controlador.progreso());
            
        }
        else {
            System.out.println("No se actualizo");
        }
        System.out.println("Presione [ENTER] para volver al menú");
        sc.nextLine();//limpiar buffer
        sc.nextLine();//el programa continuará cuando el usuario presione enter
    }
    //OPCION 3
    public void opcion3(Scanner sc){
        System.out.println("\n****PROGRESO DE HIDRATACIÓN DIARIA****");
        System.out.println("Fecha: "+controlador.fechaActual());
        System.out.println("\nMeta Diaria (ML): "+controlador.getMetaDiaria());
        System.out.println("Ingesta Acumulada: "+controlador.cantidadTotal());
        System.out.println("\nFalta: "+controlador.falta());
        System.out.println("Progreso: "+controlador.progreso());
        System.out.println("Historial de Registros de Hoy");
        controlador.historial();
        System.out.println("--------------------");
        System.out.println("¡Recuerda mantenerte hidratado!");
        System.out.println("Presione [ENTER] para volver al menú de Sostenibilidad");
        sc.nextLine();
        sc.nextLine();//el programa continuará cuando el usuario presione enter

    }
    //
    public int mensajeInicial(){

        this.mostrarMenu();
        System.out.print("Ingrese su opción: ");
        int opcion=sc.nextInt();
        return opcion;

    }

}


