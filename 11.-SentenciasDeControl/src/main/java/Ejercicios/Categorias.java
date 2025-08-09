
package Ejercicios;

import java.util.Scanner;


public class Categorias {
    public static void main(String[] args) {
        double sueldo=0;
        int categoria;
        
        Scanner consola = new Scanner(System.in);
        
        System.out.println("Introduce una categoria(1. 2. 3.)");
        categoria = Integer.parseInt(consola.nextLine());
        
        if(categoria == 1){
         sueldo = 15890 + (15890*0.10);
        }
        else if(categoria == 2){
            sueldo = 25630.89;
        }
        else if(categoria == 3){
         sueldo = 35560.20 - (35560.20 * 0.11);
        }
        else{
            System.out.println("Debe de ingresar un número de categoria válido");
        }
        /*
        Se coloca este if, porque si colocamos un numero diferente por ejemplo 5,
        por lógica no va entrar a ningun if, pero me va a imprimir la
        linea 35 con valor 0, y pues no queremos eso.
        */
        if(categoria == 1 || categoria == 2 || categoria == 3){
        System.out.println("El total del sueldo para la categoria seleccionada " + categoria + "es igual a:" + sueldo);
        }
        
    }
        
        
  
}
