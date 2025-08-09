
package ciclowhile;

import java.util.Scanner;


public class MostrandoPalabra {
    public static void main(String[] args) {
        //Declaramos variable
        String palabra;
        int i=0;
        //Objeto de tipo Scanner para introducir un dato por medio de teclado
        Scanner consola = new Scanner(System.in);
        //Introducimos un dato
        System.out.println("Introduzca una palabra");
        palabra = consola.nextLine();
        
        while(i<10){
            System.out.println(palabra);
            i++;
        }
        
      
    }
 
}
