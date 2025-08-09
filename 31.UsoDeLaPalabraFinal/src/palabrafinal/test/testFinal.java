
package palabrafinal.test;

import palabafinal.domain.Persona;


public class testFinal {
    public static void main(String[] args) {
        final int miVariable = 10;
        System.out.println("miVariable = " + miVariable);
 // miVariable = 5; ya no se puede modificar debido a la palabra reservada final        
   
    
    //Persona.MI_CONSTANTE = 5; marcaria error porque es una constante con la palabra final
    System.out.println("Mi constante: " + Persona.MI_CONSTANTE);
    
      final Persona persona1 = new Persona();
        // persona1 = new Persona(); no se puede asignar una nueva referencia a la variable persona1 ya que se marco como final
        persona1.setNombre("Juan");
        System.out.println("persona1 nombre: " + persona1.getNombre());
        persona1.setNombre("Carlos");
        System.out.println("persona1 nombre: " + persona1.getNombre());
    }
}
