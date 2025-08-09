
package ciclofor;

import java.util.Scanner;

public class NumerosPositivosNegativosFor {
    public static void main(String[] args) {
        //Declaracion de variables locales.
        int numero = 0;
        int contadorWhile = 0;
        int contadorPositivo = 0;
        int contadorNegativo = 0;
        int suma = 0;

        Scanner consola = new Scanner(System.in);

        System.out.println("Introduce 10 numeros");
        //Inicio del ciclo for.
        for (int i = 0; i < 10; i++) {

            System.out.println("Introduce un numero");
            numero = Integer.parseInt(consola.nextLine()); //Tecleamos un numero, pero como el metodo nextLine recibe una cadena, se tiene que convertir a un entero.

            //Si el numero es mayor a 0, la variable contadorPositivo va a almacenar cuantos numeros positivos se teclearon.
            if (numero > 0) {
                contadorPositivo++; //contadorPositivo = contadorPositivo + 1

            } //En caso contrario la variable contadorNegativo va a almacenar cuantos numeros negativos se teclearon.
            else {
                contadorNegativo++;
            }

            suma = suma + numero; //realiza la suma de los numeros introducidos.
        } //finaliza el ciclo for.

        //Imprime la suma y cuantos numeros positivos y negativos se introducieron.
        System.out.println("La suma de los 10 numeros es:" + suma);
        System.out.println("Los numeros positivos son :" + contadorPositivo);
        System.out.println("Los numeros negativos son :" + contadorNegativo);
    }
}
