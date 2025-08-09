
package palabafinal.domain;
/*
Si le pongo final a la clase Persona cuando se herede de la clase Empleado
va a marcar error, es decir no podria tener esta clase, clases hijas.
*/

public class Persona {
  //Cuando combinamos final con static se le conoce como constantes
    public final static int MI_CONSTANTE = 1;
    
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public final void imprimir(){
        System.out.println("Metodo Imprimir");
    
    }
}
