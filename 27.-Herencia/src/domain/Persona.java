
package domain;


public class Persona {
    //Atributos de la clase
    protected String nombre;
    protected char genero;
    protected int edad;
    protected String direccion;
    
    //Constructores sobrecargados
    
    //Constructor persona vacio
    public Persona(){
    
    }
    
    /*
    Constructor persona recibe argumento "nombre" del constructor de
    la clase hija Empleado con la palabra reservada "super"
    */
    public Persona(String nombre){
    this.nombre = nombre;
    }
    
    /*
    Constructor persona recibe 4 argumentos pasados desde la clase hija Cliente
    con la palabra reservada "super"
    */
    public Persona(String nombre, char genero, int edad, String direccion){
    //Inicializo los atributos de la clase con los valores recibidos por el constructor
    this.nombre = nombre;
    this.genero = genero;
    this.edad = edad;
    this.direccion = direccion;
    
    }
    
    //Metodos getter y setter

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    //Sobreescribo el metodo toString de la clase Object

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Persona{");
        sb.append("nombre=").append(nombre);
        sb.append(", genero=").append(genero);
        sb.append(", edad=").append(edad);
        sb.append(", direccion=").append(direccion);
        //sb.append("nombre =").append(nombre); eligo el nombre de la clase Persona.
        sb.append(", ").append(super.toString()); //manda a llamar al metodo toString de la clase Object
        sb.append('}');
        return sb.toString();
    }
    
}
