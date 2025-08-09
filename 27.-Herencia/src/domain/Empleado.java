
package domain;


public class Empleado extends Persona {
    //se usa private porque la clase empleado no tendra clases hijas.
    
    //atributos privados de la clase
    private int idEmpleado;
    private double sueldo;
    /*
    Variable estatica que sirve para contar un empleado por cada objeto
    creado.
    */
    private static int contadorEmpleado;
    
    //Constructor con conteo de empleado
    public Empleado(){
    
        this.idEmpleado = ++Empleado.contadorEmpleado;
    }
    
    /*
    Constructor "Empleado" recibiendo 2 argumentos del objeto empleado1
    desde la clase testHerencia
    */
    
    /*
     Mandamos a llamar al contructor vacio de la clase Empleado
     desde el constructor Empleado con 2 argumentos.
    */
    public Empleado(String nombre, double sueldo){
     
        this();//llama al contructor vacio de la clase Empleado.
        this.nombre = nombre;
        this.sueldo = sueldo;
        
    }
    
    //Metodos getter y setter

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
    
  /*
  Vamos a sobreescribir el comportamiento heredado de la clase padre Persona
  ya no se llamara directamente el metodo toString de la clase Persona
  sino ahora dentro de la clase hija Empleado se sobreescribira el
  comportamiento heredado de la clase padre Persona.
    
  */

    @Override
    /*
    Esta clase StringBuilder es mas eficiente ya que por cada concatenacion
    se crea un objeto de tipo String, una vez que los objetos String
    una vez creados no se pueden modificar.
    
    */
    public String toString() {
           StringBuilder sb = new StringBuilder();
        sb.append("Empleado{idEmpleado=").append(idEmpleado);
        //sb.append(", nombre=").append(this.nombre); puede ser de esta forma igual e incluso el atributo nombre es de la clase Persona
        sb.append(", sueldo=").append(sueldo);
        //mandamos a llamar el objeto persona de manera interna
        sb.append(",").append(super.toString());
        sb.append('}');
        return sb.toString();//va a regresar la cadena que se ha generado.
    }

    
    
}
