
package Test;

import Dominio.Persona;


public class PersonaPrueba {
    public static void main(String[] args) {
        //Creacion de objeto y paso de argmentos al constructor
        Persona persona1 = new Persona("Juan",5000,false);
        Persona persona2 = new Persona("Pedro",9000,true);
        
        
        
        //Impresion de objeto persona1 sin el metodo toString
        System.out.println("*********Impresion del objeto persona1 y persona2 sin el metodo toString********\n");
        System.out.println("persona1 nombre:" + persona1.getNombre());
        
        persona1.setNombre("Juan carlos"); //modificamos atributo nombre de persona1
        System.out.println("persona1 nombre con cambio:" + persona1.getNombre());
        
        System.out.println("persona1 sueldo: " + persona1.getSueldo());
        System.out.println("persona1 eliminado " + persona1.isEliminado() + "\n" );
    
        //Impresion de objeto persona2 sin el metodo toString
        System.out.println("persona2 nombre: " + persona2.getNombre());
        
        persona2.setNombre("pepe"); //modificamos atributo nombre de persona2
        System.out.println("persona2 nombre con cambio: " + persona2.getNombre());
        
        System.out.println("persona2 sueldo: " + persona2.getSueldo());
        System.out.println("persona2 eliminado: " + persona2.isEliminado() + "\n");
    
        
        /*
        No se puede modificar directamente esto valores, 
        en todo caso marcaria error, ya que tienen acceso privado.
        
        persona1.nombre = "Juan Carlos "; 
        System.out.println("nombre: " + persona1.nombre); 
        */
        
    //Impresion de objeto persona1 y persona2 con el metodo toString
    System.out.println("*********Impresion del objeto persona1 y persona2 con el metodo toString********\n");
    /*
     no es necesario el metodo toString aqui, ya que se llama
     de forma automatica al tener un metodo toString en la clase Persona.
    
    el println manda a llamar de forma automatica el toString,
    no es necesario poner persona1.toString se puede omitir y 
    si esta definido el metodo toString en la clase Persona se llama
    de forma automatica.
    */    
    System.out.println("persona: " + persona1);
    System.out.println("persona: " + persona1.toString());
    System.out.println("persona: " + persona2.toString());
    
    }
}
