
package ciclofor;

import java.util.Scanner;


public class NumerosPrimosEntreDosNumeros {
      public static void main(String[] args) {
        int numero1,numero2,minimo,maximo;
        Scanner consola = new Scanner(System.in);
          System.out.println("El programa imprimirá todos los números pares entre dos números indicados.");
          System.out.println("Introduce el primer numero");
          numero1 = consola.nextInt();
          System.out.println("Introduce el segundo numero");
          numero2 = consola.nextInt();
          
          //Ordenamos los valores de mayor a menor donde maximo es el mayor y minimo el menor
          if(numero1<numero2){
           minimo = numero1;
           maximo = numero2;
          }
          else{
           minimo = numero2;
           maximo = numero1;
          }
          
          //Recorrido para imprimir los numeros pares, el minimo +1 es para no imprimir lo que teclea el usuario por ejemplo si coloca 10, no lo deba imprimir
          for (int i = minimo+1; i < maximo; i++) {
              if(i%2==0){
                  System.out.println(i);
              }
          }
    }
}
