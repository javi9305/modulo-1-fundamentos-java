
package PalabraFinalcon3clases;


public class EjemploPalabraFinal {
    public static void main(String[] args) {
        /*
        Modificar un atributo final, no es posible modificarlo, marca error.
        ClaseFinal.VAR_PRIMITIVO = 20;
        
        
        Modificar la referencia de un atributo de tipo Object, marca error
        en lal inea 11,ya que no se puede modificar la referencia.
        ClaseFinal.VAR_PERSONA = new Persona();
        
        */
        
        /*
        Se puede modificar el estado del objeto es decir sus atributos aunque
        tenga la palabra final.
        */
        
        ClaseFinal.VAR_PERSONA.setNombre("Juan");
        System.out.println(ClaseFinal.VAR_PERSONA.getNombre());
        
        ClaseFinal.VAR_PERSONA.setNombre("Carlos");
        System.out.println(ClaseFinal.VAR_PERSONA.getNombre());
    }
}
