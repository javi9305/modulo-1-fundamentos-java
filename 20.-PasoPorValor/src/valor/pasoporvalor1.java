
package valor;


public class pasoporvalor1 {
    public static void main(String[] args) {
        var x = 10; //va a ser de tipo entero
        
        /*
         el paso de valor aplica a los tipos primitivos
        */
        System.out.println("x = " + x);
        
        cambiarValor(x);
        
        System.out.println("x = " + x);
    }
    
    /*
    - el metodo solo se puede usar dentro de esta clase.
    - si estamos dentro del main, los metodos deben de ser estaticos.
    - pasamos una copia del valor x a la variable arg.
    
    */
    private static void cambiarValor(int arg){//arg recibe 10, cuanda mandamos a llamar el metodo cambiarValor(x)
    arg = 20;
    /*
    Al terminar el metodo cambiarValor, arg se destruye
    */
        System.out.println("arg = " + arg);
    
    
    }
    
    
}
