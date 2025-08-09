
public class Empleado extends Persona {
    private double sueldo;
    
    
    
    //Constructor con 2 argumentos
    public Empleado(String nombre, int edad){
    super(nombre, edad);
    }
    
    //Constructor sobrecargado
    public Empleado(String nombre, int edad, double sueldo){
     this(nombre,edad);//se puede usar tambien super(nombre,edad);
     this.sueldo = sueldo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return super.toString() + "Empleado{" + "sueldo=" + sueldo + '}';
    }
    
    
    
    
}
