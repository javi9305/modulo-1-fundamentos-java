
package constructor;


public class Aritmetica {
    //Atributos
    int a;
    int b;
    
    //Constructor vacio
    public Aritmetica(){
        System.out.println("Ejecutando contructor");
    }
    
    //Constructor con 2 argumentos
    public Aritmetica(int a, int b){
      this.a = a;
      this.b = b;
        System.out.println("Ejecutando constructor con args");
    }
    
    //Metodo suma sin retorno ni argumentos
    public void sumar(){
    
        int resultado = this.a + this.b;
        System.out.println("resultado = " + resultado);
        
    }
    //Metodo con retorno sin argumentos
    public int sumarConRetorno(){
    
        /*
        Se puede hacer de esta forma tambien.
        int resultado = a + b;
        return resultado;
        */
        
        
        return this.a + this.b; 
    }
    
    public int sumarConArgumentos(int a, int b){
     this.a = a;
     this.b = b;
     
     return this.sumarConRetorno();
    }
    
}
