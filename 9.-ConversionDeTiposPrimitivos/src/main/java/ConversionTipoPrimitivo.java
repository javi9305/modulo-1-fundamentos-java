
import java.util.Scanner;


public class ConversionTipoPrimitivo {
    public static void main(String[] args) {
        
        //Conversion de tipo String a tipo int
        /*
        var edad = "20"; si asignamos 20 a una variable de tipo var, lo va a 
        inferir a tipo String
        Integer es la clase y parseInt es el metodo
        
        */
        var edad = Integer.parseInt("20");
        System.out.println("edad = " + edad);
        
        
        //Conversion de tipo String a un tipo double
         var valorPI = Double.parseDouble("3.1416");
         System.out.println("valorPI = " + valorPI);
         
         
         //Conversion de tipo String por consola a tipo entero
        System.out.println("Proporciona tu edad:");
        
        var consola = new Scanner(System.in); //se crea un objeto de tipo Scanner y se almacena en la variable consola.
        
        /*el usuario proporciona la edad por medio de la consola, el metodo nextLine
          toma ese valor pero como el nextLine recupera solo cadenas y no tipos enteros
          entonces lo que se hace es una conversion a tipo entero.
        */
        edad = Integer.parseInt(consola.nextLine());
        System.out.println("edad = " + edad);        
        
        
        //Conversion de tipo int a un tipo String
          
        var edadTexto = String.valueOf(10);
        System.out.println("edadTexto = " + edadTexto);
        
        //Recuperacion de un caracter en una cadena.
        
        var caracter ="hola".charAt(1);//En la posicion 1, esta la letra o
        System.out.println("caracter = " + caracter);
        
        
        System.out.println("Proporciona un caracter"); 
        /*
         el usuario escribe una palabra y toma la primera letra de esa palabra
         ya que en el metodo charAt se coloca que se imprima el caracter
         que esta en la posicion 0.
        */
        caracter = consola.nextLine().charAt(0); 
        System.out.println("caracter = " + caracter);
        
         
    }
  
}
