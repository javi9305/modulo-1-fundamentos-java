
public class Condicionales {
    public static void main(String[] args) {
        var a = 8;
        
        //Evaluacion de variables usando operadores logicos y el condicional AND
        var resultado = a >= 0 && a <= 10;
        
        //si esta dentro del rango es decir si es true entra al if
         if(resultado){
             System.out.println("Dentro del rango");
             
         }
         //en caso contrario
         else{
             System.out.println("Fuera del rango");
         }
         
         
         //Declaracion de variables tipo Boolean
         var vacaciones = false;
         var diaDescanso = false;
         
         //Uso del condicional OR
         if(vacaciones || diaDescanso){
             System.out.println("Padre puede asistir al juego del hijo");
         }
         else{
             System.out.println("El padre esta ocupado");
         }
    }
}
