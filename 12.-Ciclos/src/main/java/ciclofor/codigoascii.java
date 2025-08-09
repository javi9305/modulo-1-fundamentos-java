
package ciclofor;

public class codigoascii {
    public static void main(String[] args) {
        //256 es hasta donde llega el codigo ASCII
        for (int i = 0; i < 256; i++) {
            //realizamos la conversion de int a char para que se muestren los valores.
            System.out.println("codigos ASCII" + "." + (char)i);
        }
    }

    
}
