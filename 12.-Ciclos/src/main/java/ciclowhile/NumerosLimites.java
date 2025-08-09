
package ciclowhile;

import java.util.Scanner;


public class NumerosLimites {
    public static void main(String[] args) {
        //Tenemos un limite hasta el que tenemos que contar
        //ingresar ese limite
        
        System.out.println("Ingrese el limite hasta el que quiere contar");
        Scanner consola = new Scanner(System.in);
        int limite = consola.nextInt();
        int contador = 1;
        while(contador<= limite){
            System.out.println(contador);
            //contador = contador + 1
            contador++; //
        }
    }
  
}
