package ciclodowhile;

/*
Escribe un programa que pida el limite inferior y superior de un intervalo. Si el límite inferior es mayor que el superior lo tiene que volver a pedir. A continuación se van introduciendo números hasta que introduzcamos el 0. Cuando termine el programa dará las siguientes informaciones:

La suma de los números que están dentro del intervalo (intervalo abierto).
Cuantos números están fuera del intervalo.
He informa si hemos introducido algún número igual a los límites del intervalo.
 */
import java.util.Scanner;

public class LimiteInferiorSuperior {

    public static void main(String[] args) {
        //Declaracion de variables
        int limiteInferior, limiteSuperior, num;
        int suma = 0;
        int contador = 0;
        boolean esLimite = false;
        Scanner consola = new Scanner(System.in);

        do {
            System.out.println("Introduce el limite inferior");
            limiteInferior = consola.nextInt();
            System.out.println("Introduce el limite superior");
            limiteSuperior = consola.nextInt();

            if (limiteInferior > limiteSuperior) {
                System.out.println("Por favor introducir el limite correcto");
            }
        } while (limiteInferior > limiteSuperior);

        //Insercion de numeros
        do {
            System.out.println("Introduce un numero");
            num = consola.nextInt();

            //Se coloca este if para que no cuente al 0 como un numero fuera del intervalo.
            if (num != 0) {
                //Verificamos que los numeros esten dentro de los intervalos correspondientes(5 - 20)
                if (num > limiteInferior && num < limiteSuperior) {
                    suma = suma + num;
                } //verificamos que numeros estan fuera de los intervalos de los numeros introducidos
                else if (num <= limiteInferior || num >= limiteSuperior) {
                    contador++;
                }

                if (num == limiteInferior || num == limiteSuperior) {
                    esLimite = true;
                }
            }
        } while (num != 0);

        System.out.println("El valor de la suma de los numeros introducidos en el rango" + limiteInferior + "-" + limiteSuperior + "es de " + suma);
        System.out.println("Se han introducido un total de " + contador + "numeros fuera del intervalo " + limiteInferior + "-" + limiteSuperior);

        if (esLimite) {
            System.out.println("Alguno de los valores introducidos ha coincidido con algunos de los limites del invervalo");
        } else {
            System.out.println("No se ha introducido ningun valor igual a los limites del intervalo");
        }

    }

}
          
         
    

