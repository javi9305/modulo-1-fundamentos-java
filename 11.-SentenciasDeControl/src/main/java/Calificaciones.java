
import java.util.Scanner;


public class Calificaciones {
    public static void main(String[] args) {
        //Objeto de tipo Scanner para escribir en consola
        Scanner consola = new Scanner(System.in);
        
        System.out.println("Proporciona un valor entre 0 y 10");
        //conversion de dato de entrada tipo String a entero
        int calificacion = Integer.parseInt(consola.nextLine());
        
        //Verifica si el valor dado entre los rangos siguientes:
        
        //si el valor esta entre 9 y 10 imprime la letra A
        if(calificacion >=9 && calificacion <=10){
            System.out.println("A");
            
        }
        //si el valor esta entre 8 y 9 imprime la letra B
        else if(calificacion >=8 && calificacion <9){
            System.out.println("B");
        }
        
        //si el valor esta entre 7 y 8 imprime la letra C
        else if(calificacion >=7 && calificacion <8){
            System.out.println("C");
        }
        
        //si el valor esta entre 6 y 7 imprime la letra D
        else if(calificacion >=6 && calificacion <7){
            System.out.println("D");
        }
        
        //si el valor esta entre 0 y 6 imprime la letra F
        else if(calificacion >=0 && calificacion <6){
            System.out.println("F");
        }
        
        //de lo contrario si no esta en el rango imprime valor desconocido
        else{
            System.out.println("Valor desconocido");
        }
    }
}
