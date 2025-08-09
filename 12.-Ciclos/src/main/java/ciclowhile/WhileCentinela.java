
package ciclowhile;

import java.util.Scanner;


public class WhileCentinela {
    public static void main(String[] args) {
        //Declaracion de variable
        int numero;
        
        //Objeto de tipo Scanner para ingresar un numero por medio del teclado
        Scanner consola = new Scanner(System.in);
        //llamamos al metodo nextInt para obtener el numero desde el teclado}
        System.out.println("Ingrese un numero");
        numero = consola.nextInt();  
        
        while(numero!=35){
            System.out.println("Ingrese otro numero");
             numero = consola.nextInt();
            
        }

        
    }
}
