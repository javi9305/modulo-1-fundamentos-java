
package ciclofor;

import java.util.Scanner;

public class PedirNumerosPorTeclado {
    public static void main(String[] args) {
        int numerosIntroducir,cantidadNumeros,contadorMayor = 0,contadorMenor = 0,contadorCero = 0;
        
        Scanner consola = new Scanner(System.in);
        System.out.println("Cuantos numeros desea introducir");
        cantidadNumeros = consola.nextInt();
        
        for (int i = 0; i < cantidadNumeros; i++) {
            System.out.println("Teclee cualquier numero");
            numerosIntroducir = consola.nextInt();
            
            if(numerosIntroducir>0){
              contadorMayor++;
            }
            else if(numerosIntroducir<0){
              contadorMenor++;
            }
            else
             contadorCero++;
            
        }
        System.out.println("Los numeros introducidos mayores a cero son: " + contadorMayor);
        System.out.println("Los numeros introducidos menores a cero son: " + contadorMenor);
        System.out.println("Los numeros introducidos iguales a cero son: " + contadorCero);
    }
 
}
