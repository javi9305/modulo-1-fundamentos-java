
public class Ejemplo1 {
    public static void main(String[] args) {
        for (var contador = 0;  contador< 3; contador++) {
            //si numero no es un numero par
            
            if(contador % 2 != 0){
            /*
             detiene unicamente la iteracion actual y salta a la siguiente 
             iteracion del ciclo for
             */
            continue;
            }
            
            System.out.println("contador = " + contador);
        }
    }
}
