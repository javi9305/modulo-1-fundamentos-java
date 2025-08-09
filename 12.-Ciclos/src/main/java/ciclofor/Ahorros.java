
package ciclofor;

import java.util.Scanner;


public class Ahorros {
    public static void main(String[] args) {
        int ahorro=0,deposito;
        Scanner consola = new Scanner(System.in);
        
        
        for (int i = 0; i < 12; i++) {
            System.out.println("Introducir monto a depositar");
            deposito = consola.nextInt();
            ahorro = ahorro + deposito; 
            System.out.println(" El ahorro acumulado hasta el mes " + i + " es de: " + ahorro);
           
        }
        
        System.out.println("La persona ahorro en un año: " + ahorro);
        
    }
}
