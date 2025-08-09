
package ciclofor;

import java.util.Scanner;


public class NumeroPrimos {
    public static void main(String[] args) {
        int numero;
        Scanner consola = new Scanner(System.in);
        
        System.out.println("Introducir un numero");
        numero = consola.nextInt();
        
        boolean esPrimo =  true;
        
        for (int i = 2; i < numero; i++) {
            if((numero%i)==0){
            esPrimo = false;
            }
        }
        
        
        if(esPrimo){
            System.out.println("el numero introducido es primo");
        }else{
            System.out.println("el numero introducido no es primo");
        }
        
    }
  
}
