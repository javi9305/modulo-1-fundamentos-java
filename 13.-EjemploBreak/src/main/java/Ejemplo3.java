
public class Ejemplo3 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.println("\t Antes del break");
            break; //romple el ciclo for
            /*
            Si queremos colocar una linea de codigo despues del break
            nos marcaria un error.
            Por ejemplo colocar esta linea debajo del break marca error:
            System.out.println("\t Despues del break"); 
            */
            
        }
    }
}
