package ciclodowhile;

import java.util.Scanner;


// Este es un programa que calcula el factorial con do-while/metodo/ciclo for


/**
 * Metodo principal
 */

public class factorialconMetodo {

    public static void main(String[] args) {
    
       introducirNumeroFactorizar();
       
           
    }
    
   
 /**
 * Metodo para calcular el factorial
 *
 */   
    
    public static double calcularFactorial(double numero) {

        double factorial = 1; //Inicializamos en 1

        for (int i = 1; i <= numero; i++) { //ciclo para realizar el factorial

            factorial = factorial * i; //en la primera vuelta multiplica 1 * 1 y el resultado lo guarda en la variable factorial
        }

        return factorial; //regresa el valor final
    }

    
/**
 * Metodo para pedir cuantos numeros se van a factorizar y va a factorizar cada numero 
 */     
    
   
    public static void introducirNumeroFactorizar(){
         int numero,cantidadNumero;
         int contadorNumero;
        
         
       
        //Pide cuantos numeros se van a factorizar, en caso de tener un numero negativo, se repetira el ciclo do-while  
        do {
            System.out.println("¿Cuantos numeros desea factorizar?");
            cantidadNumero = leerDatosEntrada().nextInt();   //Tambien podria ser asi: Scanner consola = leerDatosEntrada();
            contadorNumero = 0;
         
       
      //Se teclea el numero a factorizar
        for (int i = 0; i <cantidadNumero; i++) {
            System.out.println("Introducir el numero a factorizar");
            numero = leerDatosEntrada().nextInt();
            
            double resultado = calcularFactorial(numero); //calcula y muestra el factorial
            System.out.printf("El valor factorial de " + numero +  " es : %.0f ",resultado);
            System.out.println("\n");
            contadorNumero++;
        }
        
         } while (cantidadNumero < 0 || contadorNumero == cantidadNumero); 
        
    }
    
 /**
 * Metodo para leer datos de entrada
     * @return consola
 */    
    
    public static Scanner leerDatosEntrada(){
    
     Scanner consola = new Scanner(System.in);
     
     return consola;
    
    }
    
}
