
package test;
/*
Cuando una clase esta dentro de "default package" se dice
que esta a nivel raiz.

*/
//import com.paquete.Utileria; 1° forma
//import com.paquete.*;   
//import static com.paquete.Utileria.imprimir; 2° forma

public class testUtileria {
      public static void main(String[] args) {
       // Utileria.imprimir("saludos");   1° forma
        //imprimir("Adios");     2° forma
        
        //Nombre completamente calificado de la clase utileria
        com.paquete.Utileria.imprimir("adios");
    }
}
