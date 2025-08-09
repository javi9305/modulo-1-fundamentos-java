package ciclowhile;

public class EjemploCicloWhile {
    public static void main(String[] args) {
        var contador = 0; //inicializo el contador en cero.
        
        while(contador < 3){//mientras contador sea menor que 3, seguira iterando
            
            System.out.println("contador = " + contador);
            contador++; //cuenta el numero de iteracciones
        }
    }
    
}
