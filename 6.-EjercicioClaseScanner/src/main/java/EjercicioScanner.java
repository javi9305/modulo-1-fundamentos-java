
import java.util.Scanner;


public class EjercicioScanner {
    /*Programa que permite ingresar un usuario y un titulo por medio de 
      consola usando la clase scanner.
     */
    public static void main(String[] args) {
        System.out.println("Escribe tu nombre"); //Impresion en consola.
        
        /*
        Creacion del objeto consola de la clase Scanner
        nota: la palabra reservada in nos va a permitir acceder a la consola.
        */
        
        Scanner consola = new Scanner(System.in);
        
        /*
        el metodo nexLine() nos permite leer una linea completa en 
        la consola.
        
        el usuario escribe un nombre y un titulo en la consola y los valores
        escritos son almacenados en la variable usuario y variable titulo correspondientes.
        */      
        var usuario = consola.nextLine();
        System.out.println("usuario = " + usuario);//impresion de usuario usando concatenacion
    
        System.out.println("Escribe el titulo");
        var titulo = consola.nextLine();
        
        System.out.println("Resultado: " + titulo + " " + usuario);//aplicando concatenacion
    
    }
    

}
