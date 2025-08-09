
package ciclofor;

import java.util.Scanner;

public class ForSuma {
    public static void main(String[] args) {
        //Declaracion de variables locales.
        int numero = 0;
        int suma = 0;

        Scanner consola = new Scanner(System.in);

        System.out.println("Introduce 10 numeros");
        //Inicio del ciclo for
        for (int contador = 0; contador < 3; contador++) {
            System.out.println("Introduce un numero");
            numero = Integer.parseInt(consola.nextLine());
            suma = suma + numero;//sumamos el valor que contenga suma mas numero y luego lo asignamos a la variable suma.
        }
            System.out.println("La suma de los 10 numeros es:" + suma);
    }

       
    }  

