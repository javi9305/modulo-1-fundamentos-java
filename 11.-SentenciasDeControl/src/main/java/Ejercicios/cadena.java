
package Ejercicios;

import java.util.Scanner;


public class cadena {
    
    public static void main(String[] args) {
        String cadenaCaracteres = "contrasenia";
        String contrasenia;
        //Objeto de tipo Scanner para almacenar datos desde el teclado
        Scanner consola = new Scanner(System.in);
        
        //Se ingrese un dato
        System.out.println("¿Cual es la contrasenia?");
        contrasenia = consola.nextLine(); 
        
        //Se verifica el contenido de la cadenaCaracteres con lo ingresado por el usuario
        if(contrasenia.equals(cadenaCaracteres)){
            System.out.println("contraseñia correcta");
        }
        else{
            System.out.println("contraseñia incorrecta");
        }
    }
}
