
public class Ejemplo2 {
    public static void main(String[] args) {
        
        for (int i = 0; i < 10; i++) {
            System.out.println("el valor de i es  = " + i);
            
            if(i == 5){
                /*
                con la palabra reservada break solo llegara hasta el 5, ya
                que rompe el ciclo for
                */
             break;
            }
            
        }
        
        System.out.println("Fuera del ciclo for");
    }
}
