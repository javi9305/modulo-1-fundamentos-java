
package ciclodowhile;

import java.util.Scanner;


public class NumerosHastaIntroducirCero {

    public static void main(String[] args) {
    
        Scanner consola = new Scanner(System.in);
        int numero;
        int suma = 0;
        int media;
        do{
            System.out.println("Introducir un numero(0 para salir)");
            numero = consola.nextInt();
            suma = suma + numero;
        }
        while(numero!=0);
         media = suma/2;
        System.out.println("La suma de los numeros introducidos es : " + suma);
        System.out.println("La media de los numeros introducidos es : " + media);
    }

    
}
