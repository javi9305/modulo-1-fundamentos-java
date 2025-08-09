
package palabrathis;


public class PalabraThis {
    public static void main(String[] args) {
        Persona persona = new Persona("Juan", "Perez");
        
    }
}

/*

*/
class Persona{
String nombre;
String apellido;

Persona(String nombre, String apellido){

    this.nombre = nombre; //this apunta a un objeto de tipo Persona
    this.apellido = apellido;
    System.out.println("Objeto persona usando this = " + this);//this apunta a un objeto de tipo Persona en este momento.
    /*
    objeto con variable
    Imprimir imprimir = new Imprimir();
    
    - Pasamos una referencia al metodo imprimir de tipo Persona, por ello
      en este momento estamos en el constructor de tipo Persona,
      this apunta al objeto que se esta ejecutando de tipo Persona.
    
     this contiene una referencia al objeto Persona
    */
 new Imprimir().imprimir(this);
}


}
/* el operador this funciona unicamente en el momento qe se esta 
   ejecuntando cierto objeto*/
class Imprimir{

//No es necesario este constructor ya que se crea de manera automatica, solo es para visualizar lo que hace.
public Imprimir(){
super();//el constructor de la clase Object(padre) para reservar memoria

}

public void imprimir(Persona persona){
   //el this va cambiando segun el objeto que se este utilizando.
    System.out.println("persona desde imprimir: " + persona);
    System.out.println("Impresion del objecto actual (this)" + this);
}



}