
package ciclowhile;

import java.util.Scanner;
/*
Problema:
Realiza un programa en Java que pida 10 números por teclado, haga la suma de esos 10 
números pasados por teclado, cuente los números positivos y cuente los números negativos. Usa <<do-while>>
*/

public class NumerosPositivosNegativos {
         public static void main(String[] args) {
        //Declaracion de variables locales.
        int numero = 0;
        int contadorWhile = 0;
        int contadorPositivo = 0;
        int contadorNegativo = 0;
        int suma = 0;
        
      Scanner consola = new Scanner(System.in);  
      
      System.out.println("Introduce 10 numeros");
      //Inicio del ciclo do-while
       do{
        //Va a hacer todo lo que este dentro, mientras se cumpla la condicion.   
        System.out.println("Introduce un numero");
        numero = Integer.parseInt(consola.nextLine()); //Tecleamos un numero, pero como el metodo nextLine recibe una cadena, se tiene que convertir a un entero.
       
        //Si el numero es mayor a 0, la variable contadorPositivo va a almacenar cuantos numeros positivos se teclearon.
        if(numero > 0){
          contadorPositivo++; //contadorPositivo = contadorPositivo + 1
       
        }
        //En caso contrario la variable contadorNegativo va a almacenar cuantos numeros negativos se teclearon.
        else{
          contadorNegativo++;
        }
        
        suma = suma + numero; //realiza la suma de los numeros introducidos.
        contadorWhile++; //Cuenta las vueltas del ciclo while.
        
       }
       while(contadorWhile<10); //mientras que contador sea menor a 10, va a seguir entrando al do.
       
       //Imprime la suma y cuantos numeros positivos y negativos se introducieron.
        System.out.println("La suma de los 10 numeros es:" + suma);
        System.out.println("Los numeros positivos son :" + contadorPositivo);
        System.out.println("Los numeros negativos son :" + contadorNegativo);
    }
 
}
