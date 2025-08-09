
package Ejercicios;

import java.util.Scanner;
/*
En una determinada empresa, sus empleados son evaluados al final de cada año.
Los puntos que pueden obtener en la evaluación comienzan en 0.0 y pueden ir 
aumentando, traduciéndose en mejores beneficios. Los puntos que pueden 
conseguir los empleados pueden ser 0.0, 0.4. o 0.6, pero no valores intermedios
entre las cifras mencionadas. A continuación se muestra una tabla con los 
niveles correspondientes a cada puntuación. La cantidad de dinero conseguida 
en cada nivel es de 2.400€ multiplicada por la puntuación del nivel.

Nivel	Puntuación
Inaceptable	0.0
Aceptable	0.4
Meritorio	0.6

Escribir un programa que lea la puntuación del usuario e indique su nivel de
rendimiento, así como la cantidad de dinero que recibirá el usuario.

*/

public class Evaluacion {
    public static void main(String[] args) {
        //Declaracion de variable
        double puntuacion;
        double bonificacion = 2400;
        String nivel = " ";
        
        //Objeto de tipo Scanner para ingresar datos por medio del teclado
        Scanner consola =new Scanner(System.in);
        
        //Ingreso de datos
        System.out.println("¿Cual es la puntuacion?");
        puntuacion = consola.nextDouble();
        
        if(puntuacion ==0.0){
          nivel = "Inaceptable";
        }
        else if(puntuacion == 0.4){
          nivel = "Aceptable"; 
        }
        else if(puntuacion >= 0.6){
          nivel = "Meritorio";  
         }
        
        else{
            System.out.println("Nivel fuera de lo establecido");
        }
        
        System.out.println("Tu nivel de rendimiento es: " + nivel);
        System.out.println("Te corresponde cobrar: " + puntuacion * bonificacion);
    }
 
}
