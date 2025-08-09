
package PalabraFinalcon3clases;

public class ClaseFinal {
    /*
    Variables marcadas como final:
    
    public final int varNumero = 10, esta variable como no
    se ha definido como static, no la podremos acceder con el
    nombre de nuestra clase punto el nombre de la variable asi:
    ClaseFinal.varNumero.
    
    */
    
    public final int varNumero = 10;//No se puede modificar posteriormente.
    
    //Constante en java
    public static final int VAR_PRIMITIVO = 15;
    
    /*
    una vez que le asignamos esta referencia, esta variable VAR_PERSONA ya no
    va a poder apuntar a otro objeto, sin embargo si puede modificar el 
    estado del objeto es decir sus atributos.
    */
    public static final Persona VAR_PERSONA = new Persona();
    
    //Metodo final
    public final void metodoFinal(){
    
    }
    
    
    class ClaseHija extends ClaseFinal{
    /*
    Con la palabra final en un metodo, ya no vamos a poder sobreescribir
    el comportamiento definido en la clase padre es decir el metodoFinal
        
        nota: no es posible modificar el comportamiento(sobreescritura)
        de un metodo padre marcado como final
        
    public void metodoFinal(){
        }
       
        
    */
    
    
    
    
    }
}
