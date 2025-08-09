
package Ejercicios;

import java.util.Scanner;


public class DiadelasemanaSwich {
     public static void main(String[] args) {
         int dia;
        Scanner consola = new Scanner(System.in);
        
        System.out.println("Introduce el dia");
        dia = Integer.parseInt(consola.nextLine());
        
         switch (dia) {
             case 1:
                 System.out.println("Dia lunes");
                 break;
             case 2:
                 System.out.println("Dia martes");
                 break;
             case 3:
                 System.out.println("Dia miercoles");
                 break;
             case 4:
                 System.out.println("Dia jueves");
                 break;
             case 5:
                 System.out.println("Dia viernes");
                 break;
             case 6:
                 System.out.println("Dia sabado");
                 break;
             case 7:
                 System.out.println("Dia domingo");
                 break;
             default:
                 System.out.println("Ha tecleado un numero no valido");
                 break;
         }
    }
}
