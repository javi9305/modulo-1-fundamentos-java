
public class Ejemplo3 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
          
             System.out.println("\t Antes del continue");
             /*
             el continue no sale del ciclo, una vez que se ejecuta inmediatamente va y comienza el ciclo de nuevo. 
             */
             
               continue; 
             /*System.out.println("\t Despues del continue");
               marca error el System.out.., ya que despues del continue no 
               se ejecuta nada es decir no se escribe linea de codigo.
              
               
              */ 
       }
    }
}
