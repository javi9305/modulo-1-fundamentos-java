
package ciclowhile;

import java.util.Scanner;

/*
Escribir un programa que pregunte al usuario su edad y muestre por pantalla
todos los años que ha cumplido (desde 1 hasta su edad).*/

public class ContandoEdad {
    public static void main(String[] args) {
        //Declaracion de variable
        int edad;
        int i=1;
        //Objeto de tipo Scanner para introducir datos por medio del teclado
        Scanner consola = new Scanner(System.in);
        //Introduce un dato
        System.out.println("Ingresa tu edad");
        edad = Integer.parseInt(consola.nextLine());
        System.out.println("Tu edad deslosada es:");
        while(i<=edad){
            
            System.out.println(i);
            i++;
        }
    }
  
}
