
public class SobrecargaContructores {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Juan", 25);
        System.out.println("persona " + persona1);
        
        Empleado empleado1 = new Empleado("Maria", 30,3000);
        System.out.println("empleado1 = " + empleado1);
    }
}
