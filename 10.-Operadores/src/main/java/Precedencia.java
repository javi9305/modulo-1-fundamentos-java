
public class Precedencia {
    public static void main(String[] args) {
        //Declaracion de 3 variables
        var x = 5;
        var y = 10;
        var z = ++x + y--;
        
        System.out.println("x = " + x); //resultado: 5
        System.out.println("y = " + y); //resultado: 10
        System.out.println("z = " + z);//resultado: 16
        
        /*
         4 +((5*6)/3) por prioridad se realiza lo que esta dentro del parentesis,
         luego sigue la division y por ultimo la suma.
        */
        var resultado = 4 + 5 * 6 / 3;
        System.out.println("resultado = " + resultado);
        
        /*
         se suma lo que esta dentro del parentesis, luego se hace la division
         y de ultimo se hace la multiplicacion
        */
        resultado = (4 + 5) * 6/3;
        System.out.println("resultado = " + resultado);
    }
}
