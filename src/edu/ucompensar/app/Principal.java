/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package edu.ucompensar.app;

import edu.ucompensar.modulo.ListaEnlazadaSimple;
import edu.ucompensar.modulo.ListaEnlazadaDoble;
import java.util.Scanner;
import edu.ucompensar.Servicio.Color;








/**
 *
 * @author JuanDavidRodriguezLi
 */
public class Principal {
   
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner teclado = new  Scanner(System.in);
           
        ListaEnlazadaDoble doble = new ListaEnlazadaDoble();
        ListaEnlazadaSimple simple = new ListaEnlazadaSimple();
         
        
        
       
         
         
       
         int opcion;
        
        do {
             
         Menu(); 
         opcion=teclado.nextInt();
        
         
         switch(opcion){
             case 1->   simple.AgregarTarea();
             
             
             case 2-> { simple.LeerTarea();
      
                 }
             case 3->         
                {
                    doble.leerTarea();
                    
                }
             case 4->
                {
                    
                    simple.Actualizar(teclado);
                    
                }
             case 5-> {
              teclado = new  Scanner(System.in);
             simple.EliminarTarea(teclado);
             
             }
             case 6->{
             teclado = new  Scanner(System.in);
             simple.CompletarTarea(teclado, doble);
             }
             case 7->{
             
             doble.LimpiarTarea();
             }
             default -> {
                 System.out.println(Color.RESET+"saliendo....");
             }
}
             
             
        
        
        
        
        }while( opcion != 8);
            
    }
    
    static void Menu(){
        
         System.out.println(    Color.AZUL+" *****GESTION DE TAREAS PENDIENTES***** " );
        System.out.println(     Color.ROJO+"1. Crear tarea pendiente");
            System.out.println( Color.ROJO+  "2. Leer tareas pendientes");
            System.out.println( Color.ROJO+   "3. Leer tareas completadas");
            System.out.println( Color.ROJO+  "4. Actualizar tarea pendiente");
            System.out.println( Color.ROJO+  "5. Eliminar tarea pendiente");
            System.out.println( Color.ROJO+"6. Completar tarea");
            System.out.println( Color.ROJO+ "7. Limpiar tareas completadas");
            System.out.println( Color.ROJO+  "8. Salir");
            System.out.print(   Color.AZUL+"Seleccione una opcion: ");
    }
    
    
}
