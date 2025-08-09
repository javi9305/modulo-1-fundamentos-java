
import java.util.Scanner;


public class EstacionesAñoIf {
    public static void main(String[] args) {
        System.out.println("Proporcione el mes");
        //Objeto de tipo Scanner para escribir en consola
        Scanner consola = new Scanner(System.in);
        //el usuario escribe el mes y se realiza la conversion de String a int
        var mes = Integer.parseInt(consola.nextLine());
        var estacion = "Estacion desconocida";
        
        //Verificar el mes de enero,febrero y diciembre
        if(mes == 1 || mes == 2 || mes == 12){
         estacion = "Invierno";
        }
        
        //Verificar el mes de marzo,abril y mayo
        else if(mes == 3 || mes == 4 || mes ==5){
         estacion = "Primavera";
        }
        
        //Verificar el mes de junio,julio y agosto
        else if(mes ==6 || mes == 7 || mes ==8){
        estacion = "Verano";
        }
        
        //Verificar el mes de septiembre,octubre,noviembre
        else if(mes == 9 || mes == 10 || mes == 11){
        estacion = "Otonio";
        }
        
        System.out.println("estacion = "  + estacion);
    }
    
    
    /*
    Otra forma de pedir datos de entrada para el mes
    
    System.out.println("Proporcione el mes");
    var scanner = new Scanner(System.in); 
    var mes = Integer.parseInt(consola.nextInt());
    
    La diferencia entre los metodos nextInt y nextLine incluye la lectura del
    caracter salto de linea, en cambio nextInt solamente lee el numero proporcionado
    pero no lee el caracter salto de linea.
    
    Asi que si queremos volver a leer informacion de la consola
    entonces tendriamos que usar el metodo nextInt y aparte hacer una llamada
    al metodo next para que consuma el caracter de salto de linea y entonces
    esto seria equivalente a realizar una llamada a nextLine, pero eso seria
    necesario unicamente si queremos leer mas de una vez informacion de la consola.
    
    recordemos que nextInt de forma automatica regresa un entero y ya no 
    es necesario hacer la conversion de String a int.
    
    
    */
    
}
