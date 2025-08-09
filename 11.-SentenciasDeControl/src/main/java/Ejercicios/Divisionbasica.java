
package Ejercicios;

import java.util.Scanner;


public class Divisionbasica {
    public static void main(String[] args) {
        int numero1,numero2,division;
        //Objeto de tipo Scanner para ingresar datos por teclado
        Scanner consola = new Scanner(System.in);
        
        //Se piden los datos al usuario
        System.out.println("Introduce el primer numero");
        numero1 = consola.nextInt();
        System.out.println("Introduce el segundo numero");
        numero2 = consola.nextInt();
        division = numero1 / numero2;

        //Se verifica que el divisor no sea cero
        if (numero2 == 0) {
            System.out.println("Error al dividir");
        }
        else{
            System.out.println("la division es: " + division);
        }
        
    }

}
