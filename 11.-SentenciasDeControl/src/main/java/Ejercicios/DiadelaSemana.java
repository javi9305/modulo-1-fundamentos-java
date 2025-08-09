
package Ejercicios;

import java.util.Scanner;
/*
problema:
Realiza un programa en Java que lea un número por teclado y muestre a qué día de la semana corresponde.

Si el número leído es 1 visualizará Lunes, si es 2 visualizará Martes, si es 3 visualizará Miércoles, y así sucesivamente …
*/

public class DiadelaSemana {
    public static void main(String[] args) {
         int dia;
        Scanner consola = new Scanner(System.in);
        
        System.out.println("Introduce el dia");
        dia = Integer.parseInt(consola.nextLine());
        
        if(dia == 1){
            System.out.println("Dia lunes");
        }
        else if(dia == 2){
            System.out.println("Dia martes");
        }
        else if(dia == 3){
            System.out.println("Dia miercoles");
        }
        
        else if(dia == 4){
            System.out.println("Dia jueves");
        }
        
        else if(dia == 5){
            System.out.println("Dia viernes");
        }
        
        else if(dia == 6){
            System.out.println("Dia sabado");
        }
        else if(dia == 7){
            System.out.println("Dia domingo");
        }
        
        else{
            System.out.println("Ha tecleado un numero no valido");
        }
    }
}
