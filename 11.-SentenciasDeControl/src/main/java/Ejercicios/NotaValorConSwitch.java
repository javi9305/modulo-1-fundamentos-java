
package Ejercicios;

import java.util.Scanner;

public class NotaValorConSwitch {
    public static void main(String[] args) {
      
//Creamos un objeto de la clase Scanner para introducir los datos    
Scanner consola = new Scanner(System.in);    
         int nota;

        System.out.println("Introduce la nota");
        nota = Integer.parseInt(consola.nextLine());
        
        switch(nota){
            case 5:
                System.out.println("Suficiente");
                break;
            case 6:
                System.out.println("Bien");
              break;
            case 7:
                System.out.println("Notable bajo");
                break;
            case 8:
                System.out.println("Notable alto");
                break;
            case 9:
                System.out.println("Sobresaliente");
                break;
            case 10:
                System.out.println("Matricula de honor");
                break;
                
            default:
                if(nota > 10){
                    System.out.println("Notaza");
                }
                else{
                    System.out.println("Suspenso");
                }
        }
        
        
}
        
        
    }

