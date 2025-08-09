
package Ejercicios;

import java.util.Scanner;

/*
Programa que lea dos números pasados por teclado y muestre el mayor en pantalla. Si son iguales deberá mostrar un mensaje indicándolo.

*/
public class MayorQue {
    public static void main(String[] args) {
        int numeroUno;
        int numeroDos;
        Scanner consola = new Scanner(System.in);
        
        //Introducimos por teclado numero uno y numero dos.
        System.out.println("Introduzca un numero");
        numeroUno = Integer.parseInt(consola.nextLine());
        
        System.out.println("Introduzca otro numero");
        numeroDos = Integer.parseInt(consola.nextLine());
        
        //Verificamos si el numero uno es mayor a numero dos.
        if(numeroUno >  numeroDos){
            System.out.println("El numero mayor es: " + numeroUno);
        }
        //Verificamos si el numero dos es mayor a numero uno.
        else if(numeroDos > numeroUno){
            System.out.println("El numero mayor es: " + numeroDos);
        }
        //Verificamos si los numeros son iguales.
        else{
            System.out.println("Los numeros son iguales");
        }
    }
}
