/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.ucompensar.modulo;

/**
 *
 * @author JuanDavidRodriguezLi
 */
public class ListaEnlazadaDoble {
    
     private NodoDoble cabeza;
    private NodoDoble cola;
    
    public  ListaEnlazadaDoble() {
        this.cabeza=null;
        this.cola=null;
}
    
    public void AgregarTarea(String tarea){
    NodoDoble nuevo = new NodoDoble(tarea);
    if(cabeza==null){
    cabeza=cola=nuevo;
    }else{
    cola.siguente=nuevo;
    nuevo.anterior=cola;
    cola=nuevo;
    }
    }
public void leerTarea(){
        if(cabeza==null){
            System.out.println("No hay Tareas Completadas");
            return;
        }
    System.out.println("Tareas completadas en oreden ");
    NodoDoble temp = cabeza;
    while(temp!=null){
        System.out.println("-"+temp.tarea);
        temp=temp.siguente;
    
    }
}
   
public void LeerInverso(){
        if(cola==null){
            System.out.println("No hay tareas completadas");
            return;
  }
    System.out.println("Tareas en Orden inverso");
    NodoDoble temp = cola;
    while(temp!=null){
        System.out.println("-" + temp.tarea);
        temp=temp.anterior;
    
    }
}
    public void  LimpiarTarea(){
    cabeza=null;
    cola=null;
        System.out.println("Todas las tareas Completadas han sido eliminadas");
    }

   
    }
    

