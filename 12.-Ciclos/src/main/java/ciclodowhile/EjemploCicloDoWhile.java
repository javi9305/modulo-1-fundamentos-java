
package ciclodowhile;


public class EjemploCicloDoWhile {
    public static void main(String[] args) {
        var contador = 0; //inicializo contador en cero.
        
        //hace primero lo que contiene el do y luego pasa al while
        do{
            System.out.println("contador = " + contador);
            /*
             incrementa por cada iteraccion el contador
             contador++ es la simplificacion de contador = contador + 1
            */
            contador++;
        }
        while(contador < 3); //Mientras que contador sea menor que 3, el ciclo se repite
    }
}
