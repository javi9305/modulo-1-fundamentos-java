
package Ejercicios;

import java.util.Scanner;


public class Edad {
    public static void main(String[] args) {
        //Declaracion de variable local
        int edad = 0;
        //Ingresamos una edad
        System.out.println("Ingrese una edad:");
        //objeto de tipo Scanner que pide el dato por medio del teclado
        Scanner consola = new Scanner(System.in);
        edad = consola.nextInt(); //se ingresa dato de tipo entero por teclado y se guarda en la variable edad
        
        //Se verifica la edad de la persona
        if(edad>18){
            System.out.println("Eres mayor de edad");
        }
        else{
            System.out.println("No eres mayor de edad");
        }
        
        
        
        
        
    }
}
