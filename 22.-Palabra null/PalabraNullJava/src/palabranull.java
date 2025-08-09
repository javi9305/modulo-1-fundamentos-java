
public class palabranull {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Juan");
        System.out.println("persona1 = " + persona1.obtenerNombre());
        
        Persona persona2 = persona1;
        System.out.println("persona2 " + persona2.obtenerNombre());
        
        //utilizaremos la palabra null para indicar que la persona1 ya no va a apuntar al objeto
        persona1 = null;
        
        if(persona1 != null)
            System.out.println("persona1 = " + persona1.obtenerNombre());
        else
            System.out.println("la variable persona1 no apunta a ningun objeto");
    }
}

class Persona{
String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

public String obtenerNombre(){
        return this.nombre;

}

}
