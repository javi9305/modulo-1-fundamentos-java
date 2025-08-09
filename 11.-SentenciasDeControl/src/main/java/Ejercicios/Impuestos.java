
package Ejercicios;

import java.util.Scanner;

/*
Para tributar un determinado impuesto se debe ser mayor de 16 años y 
tener unos ingresos iguales o superiores a 1000 € mensuales.

Escribir un programa que pregunte al usuario su edad y sus ingresos mensuales
y muestre por pantalla si el usuario tiene que tributar o no.*/

public class Impuestos {

    public static void main(String[] args) {
        int ingresosMensuales;
        int edad;

        //Objeto de tipo Scanner para ingresar datos por medio del teclado
        Scanner consola = new Scanner(System.in);
        System.out.println("Ingresa tu edad");
        edad = consola.nextInt();
        System.out.println("Ingresa tus ingresos mensuales");
        ingresosMensuales = consola.nextInt();

        //Verificamos si es mayor a 16 y los ingresos son iguales o mayores
        if (edad > 16 && ingresosMensuales >= 1000) {
            System.out.println("El usuario tiene que tributar");
        } else {
            System.out.println("El usuario no tiene que tributar");
        }

    }
}
