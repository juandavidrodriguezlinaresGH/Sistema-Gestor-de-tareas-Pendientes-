/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.ucompensar.modulo;

import java.util.Scanner;

/**
 *
 * @author JuanDavidRodriguezLi
 */
public class ListaEnlazadaSimple {
    
    
    private Nodo cabeza;  // Primer nodo de la lista
    
    public ListaEnlazadaSimple(){
    
        this.cabeza=null;
    }
      public void AgregarTarea() 
    {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Crear una nueva tarea");
        String tarea = scanner.nextLine();
        Nodo nuevo = new Nodo(tarea);
        if (cabeza == null) {
            cabeza = nuevo;
 
        } else {
            Nodo temp = cabeza;
            while (temp.siguiente != null) {
                temp = temp.siguiente;
 
            }
            
            temp.siguiente = nuevo;
              
        }
        System.out.println("Tarea Agregada Correctamente");
        
       
 
    }
 
    public void LeerTarea() {
       
        if (cabeza == null) {
            System.out.println("No Hay Tareas Agregadas");
 
        }else{
        System.out.println("Tares en orden");
            Nodo temp = cabeza;
            while (temp != null)
            {
                System.out.println("-" + temp.tarea);
                temp = temp.siguiente;
 
            }
        }
             
    }
 
    public void Actualizar(Scanner scanner) {
         
        
        if(cabeza==null){
            System.out.println("No hay Tareas pendientes");
        return;
        }
        
        System.out.println("Ingrese Tarea");
        String NombreTarea= scanner.nextLine();
        
        Nodo temp =cabeza;
        
        
        while(temp.siguiente != cabeza){
            
        if(temp.tarea.equals(NombreTarea)){
            System.out.println("Ingrese Nombre Nuevo de la tarea");
            NombreTarea=scanner.nextLine();
   
              temp=temp.siguiente;
              System.out.println("Tarea Actualizada correctamenta");
              
        
        }
        }
        
        System.out.println("Tarea no encontrada");
   
        
    }
    
    
    public void EliminarTarea(Scanner scanner) {
      
        if (cabeza == null) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
 
        System.out.print("Ingrese el nombre de la tarea a eliminar: ");
        String nombreTarea = scanner.nextLine();
 
        if (cabeza.tarea.equals(nombreTarea)) {
            cabeza = cabeza.siguiente;
            System.out.println("Tarea eliminada correctamente.");
            return;
        }
 
        Nodo temp = cabeza;
        while (temp.siguiente != null) {
            if (temp.siguiente.tarea.equals(nombreTarea)) {
                temp.siguiente = temp.siguiente.siguiente;
                System.out.println("Tarea eliminada correctamente.");
                return;
            }
            temp = temp.siguiente;
        }
        System.out.println("Tarea no encontrada.");
    }
    
 public void CompletarTarea(Scanner scanner ,ListaEnlazadaDoble Completadas){
     if(cabeza==null){
         System.out.println("No hay Tareas Pendientes");
         return;
     }
     System.out.println("Ingrese el nombre de la tarea completada");
     String NombreTarea =scanner.nextLine();
     //Tarea Esta en la Cabeza
     if(cabeza.tarea.equals(NombreTarea)){
     Completadas.AgregarTarea(cabeza.tarea);
     cabeza=cabeza.siguiente;
         System.out.println("Tarea movida a completadas");
         return;
     
     }
     
     
     //buscar Tarea
     Nodo temp = cabeza;
     while(temp.siguiente!=null){
         if(temp.siguiente.tarea.equals(NombreTarea));{ 
         Completadas.AgregarTarea(temp.siguiente.tarea);
         temp.siguiente=temp.siguiente.siguiente;
         System.out.println("Tarea Movida a completadas");
         return;
         
     
     }  
         
     
     } 
     temp= temp.siguiente; 
          
     System.out.println("Tarea No encontrada ");
 }
     

}   
 
 


   

    

