
package ciclofor;


public class EjemploCicloFor {
    public static void main(String[] args) {
        
        //Nota: la variable contador se destruye una vez que estamos fuera del ciclo
        
        /*
        - var contador = 0 -> inicializo variable llamada contador en cero.
        - contador < 10 -> es la condicion donde contador es menor que 10.
        - contador++ -> cuenta el no. de iteraccion.
        
         la variable contador se destruye de una vez que estamos fuera del ciclo for
       
        Inicializo variable contador; condicion: contador es menor que 10; cuenta el no.de iteracion.
        */
        for (var contador = 0; contador < 10; contador++) {
            System.out.println("contador = " + contador);    
        }
 
    }
}
