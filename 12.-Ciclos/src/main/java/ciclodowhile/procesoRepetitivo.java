
package ciclodowhile;

import java.util.Scanner;

/*
Problema:
Realiza un programa en Java que lea dos números pasados por teclado en un proceso repetitivo. Este proceso terminará cuando los números leídos sean iguales.
*/
public class procesoRepetitivo {
    public static void main(String[] args) {
        int numeroUno;
        int numeroDos;
        
      Scanner consola = new Scanner(System.in);  
      
      //Inicio del ciclo do-while
      //hace lo que este dentro del do, mientras que los numeros sean diferentes
       do{
      //Introducimos por teclado numero uno y numero dos.
        System.out.println("Introduce un numero");
        numeroUno = Integer.parseInt(consola.nextLine());
        
        System.out.println("Introduce otro numero");
        numeroDos = Integer.parseInt(consola.nextLine());
       }
       while(numeroUno!=numeroDos);//Mientras los numeros sean diferente se va a estar ejecutando el codigo dentro del do.
        System.out.println("Los numeros son iguales");
    }
}
