
package Ejercicios;

import java.util.Scanner;


public class NotaValorConElseIf {
    public static void main(String[] args) {
        float nota;
        Scanner consola = new Scanner(System.in);
        nota = Float.parseFloat(consola.nextLine());
        
        
        
        
        if(nota < 5){
            System.out.println("Suspenso");
        }
        else if(nota >= 5 && nota <=6){
            System.out.println("Aprobado");
        }
        else if(nota >= 6 && nota <=7){
            System.out.println("Bien");
            
        }
        else if(nota >= 7 && nota <=8){
            System.out.println("Notable bajo");
        }
        else if(nota >=8 && nota <=9){
            System.out.println("Notable alto");
        }
        else if(nota >= 9 && nota<=10){
            System.out.println("Sobresaliente");
        }
        else{
            System.out.println("Matricula de honor");
        }
    }
    
}
