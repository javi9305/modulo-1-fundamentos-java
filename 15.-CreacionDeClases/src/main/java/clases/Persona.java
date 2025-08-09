
package clases;

public class Persona {
    /*
    Nota. El constructor se agrega de forma automatica
          para poder crear un objeto de la clase Persona.
    
          En vez de tener el constructor creado asi:
          
          public Persona()
          {
    
          }
       
          Java lo que hace es agregarlo de forma automatica
          siempre y cuando no tenga el objeto que se cree
          no envie parametros al constructor persona.
    */
    
    //Atributos 
    public String nombre;
    public String apellido;
    
    //Metodos
    public void desplegarInformacionDePersona(){
        
        //Impresion de los atributos
        System.out.println("Nombre: " + nombre);
        System.out.println("apellido = " + apellido);
        
    }
}
