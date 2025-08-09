
package Ejercicios;

import java.util.Scanner;

 /*
 Escribir un programa para una empresa que tiene salas de juegos para todas
las edades y quiere calcular de forma automática el precio que debe cobrar a 
sus clientes por entrar. El programa debe preguntar al usuario la edad del 
cliente y mostrar el precio de la entrada. Si el cliente es menor de 4 años 
puede entrar gratis, si tiene entre 4 y 18 años debe pagar 5€ y si es mayor 
de 18 años, 10€.*/

public class SalaDeJuegos {
    public static void main(String[] args) {
        //Declaracion de variables
        int edad;
        double precioEntrada;
        
        //Objeto de tipo Scanner para ingresar datos por medio del teclado
        Scanner consola = new Scanner(System.in);
        //Ingreso del dato
        System.out.println("Ingrese su edad");
        edad = consola.nextInt(); //obtiene un entero por teclado
        
        //Verificamos si el cliente puede entrar gratis o debe pagar
        if(edad<4){
            precioEntrada =0;
        }
        else if(edad<18){
            precioEntrada =4;
        }
        else{
            precioEntrada =10;
        }
        //Mostrar precio
        System.out.println("El precio de la entrada es: " + precioEntrada);
    }
}
