package com.proyecto.controlador;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

import com.proyecto.modelo.RegistroHidratacion;
//import java.time.format.DateTimeFormatter;
import com.proyecto.vista.VistaHidratación;


public class ControladorHidratacion {

    //arraylist vacío tipo registHidrat
    private ArrayList<RegistroHidratacion> registros = new ArrayList<>();
    private double metaDiaria;
    private Scanner sc;
    private VistaHidratación vista;

    //constructor
    public ControladorHidratacion(Scanner sc){
        this.metaDiaria = 2500;
        this.sc = sc;
        this.vista = new VistaHidratación(this, sc);
    }

    public ControladorHidratacion(){
        this.metaDiaria = 2500;
        this.sc = null;
        this.vista = null;
    }
    //getters and setters
    public double getMetaDiaria() {
        return metaDiaria;
    }
    public void setMetaDiaria(double metaDiaria) {
        this.metaDiaria = metaDiaria;
    }
    public void setRegistro(ArrayList<RegistroHidratacion> registros){
        this.registros=registros;
    }
    public ArrayList<RegistroHidratacion> getRegistros(){
        return registros;
        
    }
    //el método va a registrar la hora y la cantidad, primero se va a crear un objeto de tipo Registro y eso lo vamos a añadir al ArrayList
    public void registrarIngesta(LocalTime hora,double cantidadMl){
        RegistroHidratacion registro=new RegistroHidratacion(hora, cantidadMl);
        registros.add(registro);

    }
    //el metodo va a sumar las cantidades en ml, primero va a recorrer el arraylist, luego va a filtrar por cantidades y va a sumar 
    //las cantidades 
    public double cantidadTotal(){
        double suma=0;
        for(RegistroHidratacion registro: registros){
            suma+=registro.getCantidadMl();        
        }
        return suma;
        
    }
    //metodo para obtener hasta la penultima cantidad y sumar todo eso 
    public double cantidadParcial(){
        double parcial=0;
        int posicion=1;
        for(RegistroHidratacion registro: registros){
            if(posicion<registros.size()){
                parcial+=registro.getCantidadMl();
            }
            posicion++;
        }

        return parcial;
    }
    //metodo para presentar el progreso en porcentaje 
    
    public String progreso(){
        double porcentaje = cantidadTotal() / metaDiaria;
        int bloquesLlenos = (int)(porcentaje * 20);
        int bloquesVacios = 20 - bloquesLlenos;

        //se creó un obj de tipo StringBuilder que posee metodo para trabajar con cadenas de caracteres
        StringBuilder sb = new StringBuilder("[");
        for(int i=0; i<bloquesLlenos; i++) sb.append("=");
        for(int i=0; i<bloquesVacios; i++) sb.append("-");
        sb.append("] ");
        sb.append((int)(porcentaje * 100)).append("% (")
          .append((int)cantidadTotal()).append("/")
          .append((int)metaDiaria).append(")");

        return sb.toString();
    }
    //metodo de confirmacion para el usuario, para ver si me modifica la meta diaria 
    public boolean confirmar(char letra, double cantidadMl){
        if(letra=='S'||letra=='s'){
            this.metaDiaria=cantidadMl;
            return true;
        }
        else {
            return false;
        }
        
    } 
    //metodo para la fecha actual
    public LocalDate fechaActual(){
        LocalDate fechaActual = LocalDate.now();
        return fechaActual;
    }
    //metodo de la diferencia entre la meta diaria e ingesta acumulada
    public double falta(){
        return getMetaDiaria()-cantidadTotal();
    }
    //metodo para mostrar el historial del dia
    public void historial(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");

        for(RegistroHidratacion registro: registros){
            String hora = registro.getHora().format(formatter);
            System.out.println("- "+ hora +": " +registro.getCantidadMl() +" ml");
        }
    } 
    
    //
    public void iniciarHidratacion(){
        if (vista == null || sc == null) {
            System.out.println("No hay interfaz de consola disponible para hidratación.");
            return;
        }
        //creamos un objeto de tipo Controlador para enviarlos como parámetro a la vista, pero no se lo va a usar en el main
        //Creamos un objeto de tipo Vista para que el main lo use
        int opcion = 0;
        //se hará un ciclo para que el usuario decida salir del menu cuando quiera (condicion, que si presiona la opcion 4 sale del menú)
        do {
            opcion = vista.mensajeInicial();
            switch (opcion) {
                case 1:
                    vista.opcion1(sc);   
                    break;
                case 2:
                    vista.opcion2(sc);
                    break;
                case 3:
                    vista.opcion3(sc);
                    break;
                case 4:
                    System.out.println("\nGracias por usar el programa"); //case 4 para despedir al usuario
                    break;
                default: 
                    System.out.println("\nOpcion incorrecta, ingrese un numero entre 1 y 4");
                    break;
            }
            
        } while (opcion!=4);

    }
   
}


