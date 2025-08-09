
package ciclofor;

import java.util.Scanner;


public class exponentebasico {
    public static void main(String[] args) {
        int base,exponente,resultadoPotencia = 1;
        Scanner consola = new Scanner(System.in);
        
        System.out.println("Introducir numero base");
        base = consola.nextInt();
        System.out.println("Introducir numero exponente");
        exponente = consola.nextInt();
        
        
        
        for (int i = 0; i < exponente; i++) {
            resultadoPotencia = resultadoPotencia * base;
        }
        
        System.out.println("el resultado de la potencia es: " + resultadoPotencia);
    }
 
}
