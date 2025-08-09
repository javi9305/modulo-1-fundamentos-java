
package ciclofor;



public class TablaDeMultiplicarNumeros {

    public static void main(String[] args) {
        int resultadoMultiplicacion;

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 10; j++) {
                resultadoMultiplicacion = i * j;
                System.out.println("la tabla de multiplicar de: " + i + " es: " + i + " x " + j + " = " + resultadoMultiplicacion);
                if(j==10){
                    System.out.println("");
                }
            }

        }

    }
}
