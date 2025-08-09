
package constructor;


public class PruebaAritmetica {
    public static void main(String[] args) {
        /*
        - las variables locales se destruyen cuando se termina de ejecutar
        el metodo.
        - var solo se puede usar cuando trabajamos con variables locales
        */
        
        miMetodo();
        
        //Creo un objeto de tipo Aritmetica
        Aritmetica aritmetica1 = new Aritmetica();
        System.out.println("aritmetica a: " + aritmetica1.a);
        System.out.println("aritmetica b: " + aritmetica1.b);
        
        //Creo un segundo objeto pasandole al constructor 2 argumentos.
        Aritmetica aritmetica2 = new Aritmetica(5,8);
         System.out.println("aritmetica2 a: " + aritmetica2.a);
        System.out.println("aritmetica2 b: " + aritmetica2.b);
    }
    
    public static void miMetodo(){
    /*
     la variable "a" esta fuera del alcance donde fue definida
     por ello marca error y se estuvo que comentar.
   
        a = 10;
    */
        System.out.println("Otro metodo");
   
    }
}
