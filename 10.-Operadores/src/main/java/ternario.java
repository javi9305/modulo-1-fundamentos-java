
import java.util.Scanner;


public class ternario {
    public static void main(String[] args) {
        //Ejemplo 1
        //Verifico si el numero 3 es mayor que 2 usando el operador ? (aplica en casos sencillos)
        var resultado = (3 > 2) ? "verdadero":"Falso";
        System.out.println("resultado = " + resultado);
        
        //Ejemplo 2
        //Verifico si el numero asignado es un numero par o impar
        var numero = 8;
        resultado = (numero % 2 == 0) ? "Numero par" : "Numero impar";
        System.out.println("resultado = " + resultado);
        
        //Ejemplo 3
        //Creando objeto de la clase Scanner
        Scanner consola = new Scanner(System.in);
        
        System.out.println("Proporciona el numero 1");
        int numero1 = Integer.parseInt(consola.nextLine());
        
        System.out.println("Proporciona el numero 2");
        int numero2 = Integer.parseInt(consola.nextLine());
        
        //Verifico cual de los 2 numeros proporcionado por el usuario es mayor.
        System.out.println("El numero mayor es:");
        System.out.println(numero1 > numero2 ? numero1 : numero2);
        
        
        //Ejemplo 4
       /*
       el operador ternario es un operador condicional  y nos puede ayudar para simplificar  una estructura de tipo if/else
       var resultado (expresion que se evalua) ? true -> corresponde a la seccion en caso de que la expresion sea verdadera : false -> y despues de los 2 puntos tiene la 
       seccion que corresponde si la expresion es falsa, entonces se ejecuta esta parte del codigo.
       el operador ternario se recomienda utilizar si son expresiones sencillas y si son expresiones mas complejas se recomienda usar if/else.
      
       */

        
        //Verifico si el numero 3 es mayor que 2 usando el operador ?.
        var resultado1 = (3 > 2) ? "verdadero " : false ; //puede regresar un string o un boolean y se asigna a la variable resultado.
        System.out.println("resultado = " + resultado);
        
        //Verifico si el numero asignado por default es un numero par o impar
      var numero3 = 8;
      resultado = (numero % 2 == 0) ? "Numero par" : "Numero impar"; //si el resultado de la expresion es numero par se asigna a la variable resultado.
        System.out.println("resultado = " + resultado);  
        
        
        
    }
    
}
