
package pasoporreferencia;


public class referencia {
        public static void main(String[] args) {
        Persona persona = new Persona();
        
        persona.cambiarNombre("Juan");
        System.out.println("Valor nombre: " + persona.obtenerNombre());
        /*
        Paso por referencia
        Esto quiere decir que desde otros metodos podemos cambiar los valores
        de los atributos del objeto al cual estamos apuntando, a diferencia
        de los tipos primitivos en el cual unicamente se pasa una copia del valor
        y no se pueden modificar los valores desde los otros metodos cuando
        trabajamos con objetos esto es diferente.
        */
        
        /*
        lo que estamos pasando en la llamada de este metodo es unicamente
        la referencia del objeto al cual esta apuntando es decir la variable persona
        esta apuntando al objeto persona (new Persona)(es decir la referencia que tiene la variable persona).
        */
        modificarPersona(persona); //Debe ser un metodo estatico para que se pueda mandar a llamar.
        
        System.out.println("valor nombre modificado: " + persona.obtenerNombre());
      
             
    }

    //va a modificar el valor del atributo nombre del objeto que hemos pasado como referencia
   private static void modificarPersona(Persona personaArg) {
       personaArg.cambiarNombre("Carlos");
    }    
}
