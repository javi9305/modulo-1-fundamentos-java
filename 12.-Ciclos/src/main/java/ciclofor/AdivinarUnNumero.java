/*
Crea una aplicación que permita adivinar un número. La aplicación genera un 
número aleatorio del 1 al 100. A continuación va pidiendo números y va 
respondiendo si el número a adivinar es mayor o menor que el introducido,a 
demás de los intentos que te quedan (tienes 10 intentos para acertarlo). El
programa termina cuando se acierta el número (además te dice en cuantos 
intentos lo has acertado), si se llega al limite de intentos te muestra 
el número que había generado.
*/

package ciclofor;

import java.util.Scanner;


public class AdivinarUnNumero {

    public static void main(String[] args) {
        int intentos = 10;
        int numeroGenerado = (int)(Math.random() * 100 + 1); //metodo ramdon de la clase Math genera un numero aleatorio
        int numeroIntroducido;
        int contador = 0;
        Scanner consola = new Scanner(System.in);

        for (int i = 0; i < intentos; i++) {
            System.out.println("Introducir un numero");
            numeroIntroducido = consola.nextInt();

            if (numeroGenerado > numeroIntroducido) {
                System.out.println("Numero a adivinar es mayor que el numero introducido");
                contador++;
            } else if (numeroGenerado < numeroIntroducido) {
                System.out.println("Numero a adivinar es menor que el numero introducido");
                contador++;
            } else {
                
                System.out.println("Numero encontrado");
                System.out.println("has necesitado: " + contador + " intentos");
                break;
                
            }

        }
        if(contador==10){
        System.out.println("Lo siento perdiste tus: " + contador + "intentos");
        System.out.println("el numero generado es:" + numeroGenerado);
        }
    }

}
