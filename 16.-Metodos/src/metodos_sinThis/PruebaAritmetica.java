
package metodos_sinThis;


public class PruebaAritmetica {
    public static void main(String[] args) {
        
    //Creacion del objeto tipo Aritmetica
    Aritmetica aritmetica = new Aritmetica();
    
    //Se realizan las operaciones correspondientes y los resultados son asignados a cada variable.
    int resultadoSuma = aritmetica.sumar(5, 2);
    int resultadoResta = aritmetica.restar(4, 2);
    int resultadoMultiplicacion = aritmetica.multiplicar(8, 5);
    double resultadoDividir = aritmetica.dividir(10, 3);
    
    
        System.out.println("resultado = " + resultadoSuma);
        System.out.println("resultado = " + resultadoResta);
        System.out.println("resultado = " + resultadoMultiplicacion);
        System.out.println("resultado = " + resultadoDividir);
    }
}
