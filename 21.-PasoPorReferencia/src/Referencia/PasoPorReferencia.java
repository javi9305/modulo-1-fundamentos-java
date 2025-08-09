
package Referencia;

import Clase.Persona;


public class PasoPorReferencia {
    public static void main(String[] args) {
        
        Persona persona1 = new Persona();
        persona1.nombre = "Juan";
        System.out.println("Persona1 nombre: " + persona1.nombre);
        persona1 = cambiarValor(persona1);
        //cambiarValor(persona1);
        System.out.println("Persona1 cambio nombre: " + persona1.nombre);
    }
    
    
       public static Persona cambiarValor(Persona persona){
    
        persona.nombre = "Karla";
        
        if(persona == null){
       
            System.out.println("valor de persona invalido: null");
            return null;
       
       
       }
        else{
       
         persona.nombre="karla";
         return persona;
    
    }
       
    
    /*
    public static void cambiarValor(Persona persona){
    
        persona.nombre = "Karla";
        
    - De forma implicita cuando tenemos un metodo void al final existe un
    return que hace que regrese la llamada del metodo.
    }

 */
}
}