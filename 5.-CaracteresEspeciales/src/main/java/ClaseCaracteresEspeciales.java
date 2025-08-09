//Este programa imprimira los caracteres especiales
public class ClaseCaracteresEspeciales {
    public static void main(String[] args) {
       var nombre = "Karla"; //declaracion de variable asignadole un valor. 
       
       //Impresion de los diferentes caracteres especiales.
        System.out.println("Nueva linea: \n" + nombre);//caracter salto de linea
        System.out.println("Tabulador: \t" + nombre); //caracter tabulador
        System.out.println("Retroceso: \b\b" +nombre);//regresa una posicion
        System.out.println("Comilla simple: \'" +nombre+ "\'");
        System.out.println("Comilla doble: \"" + nombre + "\"");
        
        System.out.println("Saludos");//ln = line new es decir nueva linea
        System.out.print("Adios");//Cuando se imprima hasta luego no hara el salto de linea ya que no contiene el ln
        System.out.println("Hasta luego");
    }
 
}
