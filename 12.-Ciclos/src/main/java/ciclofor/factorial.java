package ciclofor;

import java.util.Scanner;

public class factorial {
    //Declaracion de variables
    
    
    public static void main(String[] args) {
        int num1, resultadoFactorial =1;
        //Declaracion de objeto scanner
        Scanner consola = new Scanner(System.in);
        System.out.println("Introducir un numero");
        num1 = consola.nextInt();
        
        for (int i = 1; i <= num1; i++) {
            resultadoFactorial = resultadoFactorial * i;
        }
        
        System.out.println("el resultado factorial es: " + resultadoFactorial);
    }
}
