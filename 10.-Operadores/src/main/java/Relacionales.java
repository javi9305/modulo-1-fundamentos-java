
public class Relacionales {
    public static void main(String[] args) {
        //Declaracion de variables
        var a = 3;
        var b = 2;
        
        /*
        > significa mayor que
        >= significa mayor o igual que
        
        Comparacion de "a" es mayor a "b" y si es true se asigna a 
        a la variable g.
        */
        var g = a >= b;
        System.out.println("g = " + g);
        
        
        //Evaluacion de numero par
        /*
        Si el numero es par entra al if y si no entra al else.
        
        Se evalua la expresion dentro del if, en este caso a vale 3
        entonces se saca el residuo es decir 3 divido entre 2, su
        residuo seria 1 y como 1 no es igual a 0 entonces la expresion
        seria false y estaria entrando en el else.
        
        */
        if(a % 2 == 0){
            System.out.println("Es un numero par");
        }
        
        else{
            System.out.println("Es un numero impar");
        }
        
        //Evaluacion de un adulto
        var edad = 10;
        var adulto = 18;
        //Verifica si es un adulto o un menor de edad.
        if (edad >=adulto) {
            System.out.println("Es un adulto");
        } else{
            System.out.println("Es menor de edad");
        }
        
    }
}
