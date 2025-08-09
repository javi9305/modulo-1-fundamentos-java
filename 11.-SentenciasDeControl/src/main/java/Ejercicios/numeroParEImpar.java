
package Ejercicios;

import java.util.Scanner;


public class numeroParEImpar {
    
    public static void main(String[] args) {
        int numero;
        //Declaramos un objeto de tipo Scanner para poder ingresar el dato
        Scanner consola = new Scanner(System.in);
        //Ingresamos un numero entero
        System.out.println("Ingrese un número");
        numero = consola.nextInt();

        //Verificamos si el nmero es par o impar
        if (numero % 2 == 0) {
            System.out.println("El numero " +numero + " es par");
        } else {
            System.out.println("El numero " +numero +  " es impar");
        }
    }

 
    
}
