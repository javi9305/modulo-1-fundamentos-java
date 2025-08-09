
public class ejemplo1 {
    public static void main(String[] args) {
        for (var contador = 0; contador < 3; contador++) {
            
            if(contador % 2 == 0){
                System.out.println("contador = " + contador);
                /*
                Detenemos completamente un bucle
                si queremos solamente imprimir un numero primo se rompe
                el ciclo con la palabra reservada break
                */
                break;
            }
            
        }
    }
}
