
package ciclodowhile;

import java.util.Scanner;
/*
Problema:
Programa que lea 10 números desde teclado en un proceso repetitivo y muestre la suma. Realizar el programa con <<do-while>>
*/

public class DowhileSuma {
    public static void main(String[] args) {
        //Declaracion de variables locales.
        int numero = 0;
        int contador = 0;
        int suma = 0;
        
      Scanner consola = new Scanner(System.in);  
      
      System.out.println("Introduce 10 numeros");
      //Inicio del ciclo do-while
       do{
        //Va a hacer todo lo que este dentro, mientras se cumpla la condicion.   
        System.out.println("Introduce un numero");
        numero = Integer.parseInt(consola.nextLine());
        suma = suma + numero;//sumamos el valor que contenga suma mas numero y luego lo asignamos a la variable suma.
        contador++; // contador = contador + 1 -> va sumando de uno en uno, esta variable se ocupa para tener el control del ciclo while.
       }
       while(contador<10); //mientras que contador sea menor a 10, va a seguir entrando al do.
        System.out.println("La suma de los 10 numeros es:" + suma);
    }  
    }

