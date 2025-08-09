
package EjemploEstatico;


public class Persona {
    /*
    los atributos se asocian con un objeto (instancia)
    */
    private int idPersona;
    private String nombre;
    //Este atributo se asocia con la clase
    private static int contadorPersonas; 
    
    public Persona(String nombre){
    this.idPersona = ++ contadorPersonas; //contara cada objeto que se cree.
    this.nombre = nombre;
    }
    
    public int getIdPersona(){
     return this.idPersona;
    }
    
    public String getNombre(){
     return this.nombre;
    }
    
    public void setNombre(String nombre){
     this.nombre = nombre;
    }
    
    public static int getContadorPersonas(){
     return contadorPersonas;
    }
    
    public String toString(){
    return "idPersona: " + idPersona + ", Nombre: " + nombre + ",contadorPersonas " + contadorPersonas;
    }
}
