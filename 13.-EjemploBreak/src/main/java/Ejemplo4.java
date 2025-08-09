
public class Ejemplo4 {
    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
             System.out.println(i + ":\tAntes del break");
             
             if(i % 3 == 0){
              break;
             }
             
              System.out.println(i + ":\tDespues del break");
        }
        System.out.println("Al final");
    }
}
