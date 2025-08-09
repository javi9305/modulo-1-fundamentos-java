
public class Asignacion {
    public static void main(String[] args) {
       //Declaracion de variables
       int a = 3, b = 2;
       //Se realiza operacion aritmetica y el resultado es asignado a c
       int c = a + 5 - b;
       
        System.out.println("c = " + c);
        
        //Asignacion de valor con la misma variable
        a +=1; //es una abreviacion de  a = a + 1
        System.out.println("a = " + a);
        
        a += 3; //es una abreviacion de a = a + 3
        System.out.println("a = " + a);
        
        a -= 2; //es una abreviacion de a = a - 2
        System.out.println("a = " + a);
        
        a *= 4; //es una abreviacion de a = a * 4
        System.out.println("a = " + a);
        
        a /= 5; //es una abreviacion de a = a / 5
        System.out.println("a = " + a);
        
        a %= 2; //es una abreviacion de a = a % 2
        System.out.println("a = " + a);
        
    }
    
}
