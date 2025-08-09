
package valor;


public class PasoPorValor {
    public static void main(String[] args) {
        var x = 10;
        System.out.println("x = " + x);
        /*
         la variable x solo enviara al metodo una copia
         del valor de x.
        */
        cambioValor(x);
        
        /*
        se manda el argumento x que en este caso es 10
        al metodo cambioValor y dicho metodo va a regresar
        el valor de 15 y se guardara en la variable x.
        x = cambioValor(x);
        */
    }
    
    
    public static void cambioValor(int arg1){
    
        System.out.println("arg1 = " + arg1);
        arg1 = 15;//aunque se modifique este valor, la x sigue teniendo el mismo valor.
    
    }
    
    
    /*
    Si queremos regresar el valor modificado de arg1 = 15 hariamos
    lo siguiente:
    
    - Cambiamos el tipo de dato void por int.
    public static int cambioValor(int arg1){
    
    System.out.println("arg1 = " + arg1);
        arg1 = 15;
    
    - retorna el valor de arg1
    return arg1;
    
    }
    
    
    */
    
}
