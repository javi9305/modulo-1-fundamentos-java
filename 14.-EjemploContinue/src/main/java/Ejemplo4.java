public class Ejemplo4 {
    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
         System.out.println(i + "\t Antes del continue");
               
               if(i%2 == 0){
                 continue;
               }
               System.out.println(i + "\tDespués del continue");   
        }
    }
    
}
