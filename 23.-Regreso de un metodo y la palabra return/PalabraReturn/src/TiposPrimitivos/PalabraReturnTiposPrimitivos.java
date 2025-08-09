
package TiposPrimitivos;


public class PalabraReturnTiposPrimitivos {
    public static void main(String[] args) {
      sumarSinRetornarValor(3,6);
      int resultado = sumarRetornandoValor(0,0);  
        System.out.println("resultado sumar retornando valor = " + resultado);
    }
    
    private static void sumarSinRetornarValor(int a, int b){
        System.out.println("El resultado de sumar sin retornar valor: " + (a + b) );
    }
    
    private static int sumarRetornandoValor(int a, int b){
     if(a == 0 && b ==0){
         System.out.println("Debe proporcionar valores distintos de cero");
         return 0;
     }
    
        System.out.println("Los valores proporcionados son distintos de cero");
        return a + b;
    }
    
}
