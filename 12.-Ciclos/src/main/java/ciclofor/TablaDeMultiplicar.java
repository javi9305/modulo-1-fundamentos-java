
package ciclofor;

import java.util.Scanner;


public class TablaDeMultiplicar {
    public static void main(String[] args) {
        int numero,resultadoMultiplicacion;
        Scanner consola = new Scanner(System.in);
        
        System.out.println("Realizar un algoritmo que muestre la tabla de multiplicar de un número introducido por teclado");
        numero = consola.nextInt();
        
        for (int i = 1; i <= 10; i++) {
            resultadoMultiplicacion = numero * i;
            System.out.println("la tabla de multiplicar de: " + numero + "es: " + numero + " x " + i + " = " + resultadoMultiplicacion);
        }
    }
}
