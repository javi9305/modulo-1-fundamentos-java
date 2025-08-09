//Verifica los tipos de datos con la palabra reservada var
public class TipoVar {
    
    /*
    Para realizar debug se coloca el puntero del mouse en la linea
    de codigo donde queremos que se detenga por ejemplo se da clic 
    a la izquierda de la linea 13, se pondra un cuadrado rosa y 
    seleccionara la linea es decir estamos colocando el punto de ruptura
    sobre la linea de codigo, despues de eso damos clic derecho y 
    seleccionamos debug file y si queremos recorrer linea por linea
    presionamos en Step Over o f8
    
    
    */
    
    public static void main(String[] args) {
        var numeroEntero = 10;
        System.out.println("numeroEntero = " + numeroEntero);
        
        var numeroDouble = 10.0;
        System.out.println("numeroDouble = " + numeroDouble);
        
        var numeroFloat = 10.0F;
        System.out.println("numeroFloat = " + numeroFloat);
    }
 
}
