
package Test;

import Dominio.Persona;


public class PruebaPersona {
    private int contador; //contexto dinamico
    public static void main(String[] args) {
        
        Persona persona1 = new Persona("Juan");
        Persona persona2 = new Persona("Karla");
        
        
        imprimir(persona1);
        imprimir(persona2);
        
        
    }
    
    public static void imprimir(Persona persona){
        System.out.println("persona = " + persona);
    
    }
    
    //Este metodo aun no ha sido invocado
    public int getContador(){
     imprimir(new Persona("Carlos")); //metodo estatico imprimir
     return contador;
    }
}
