
package Ejercicios;

import java.util.Scanner;
/*

Los tramos impositivos para la declaración de la renta en un determinado país
son los siguientes:

Renta	Tipo impositivo
Menos de 10000€	5%
Entre 10000€ y 20000€	15%
Entre 20000€ y 35000€	20%
Entre 35000€ y 60000€	30%
Más de 60000€	45%
Escribir un programa que pregunte al usuario su renta anual y muestre por 
pantalla lo que tiene que pagar.





*/

public class Renta {
    public static void main(String[] args) {
        //variables
        int rentaAnual;
        int tipoImpositivo;
        
        //Objeto de tipo Scanner para ingresar los datos por medio de teclado
        Scanner consola = new Scanner(System.in);
        
        //Ingreso de los datos
        System.out.println("¿Cual es su renta?");
        rentaAnual = consola.nextInt();
        
        if(rentaAnual<1000){
            tipoImpositivo = 5;
        }
        
        else if(rentaAnual <2000){
            tipoImpositivo = 15;
        }
        
         else if(rentaAnual <3500){
           tipoImpositivo = 20; 
        }
        
         else if(rentaAnual <6000){
           tipoImpositivo = 30; 
        }
         else{
            tipoImpositivo = 45;
         }
    
        //Muestra por pantalla la renta por el tipo impositivo correspondiente
        System.out.println("Tienes que pagar: " + rentaAnual *(tipoImpositivo/100));
    }
}
