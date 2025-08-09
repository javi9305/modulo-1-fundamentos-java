
package Dominio;


public class Persona {
    /*
    Nota: los atributos no estaticos es decir los atributos de cada objeto se le 
    vuelve a asignar su valor por default cada que creamos
    un nuevo objeto.
    */
    private int idPersonaNoEstatico;
    private int idPersona;
    private String nombre;
    
    //Permite contar cuantos objetos de tipo Persona se han creado
    private static int contadorPersona;//la variable estatica al asociarse a la clase no pierde su valor
    private int contadorPersonaNoEstatico;
    
    public Persona(String nombre){
    
        this.nombre = nombre;
        //incrementa el contador por cada objeto nuevo.
        Persona.contadorPersona++;
        contadorPersonaNoEstatico++;
    
    //Asignamos a idPersona el contadorPersona.
    this.idPersona = Persona.contadorPersona;
    //Asignamos a idPersonaNoEstatico el contadorPersonaNoEstatico
    this.idPersonaNoEstatico = contadorPersonaNoEstatico;
    
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public static int getContadorPersona(){
     return contadorPersona;
    }
    
    public static void setContadorPersona(int aContadorPersona){
     contadorPersona = aContadorPersona;
    }
    
    @Override
    public String toString() {
        return "Persona{" + "idPersonaNoEstatico = " + idPersonaNoEstatico + ", idPersona = " + idPersona + ", nombre = " + nombre + '}';
    }
    
}
