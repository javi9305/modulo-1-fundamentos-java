
package metodos_UsoThis;

public class PruebaAritmetica {
    public static void main(String[] args) {
        
        Aritmetica aritmetica1 = new Aritmetica();
        aritmetica1.a = 3;
        aritmetica1.b = 2;
        aritmetica1.sumar();
        
        //Imprime el resultado de un metodo de retorno.
        int resultado = aritmetica1.sumarConRetorno();
        System.out.println("Resultado desde la clase aritmetica = " + resultado);
    
        resultado = aritmetica1.sumarConArgumentos(5, 8);
        System.out.println("Resultado con argumentos " + resultado);
    
    }
    
}
