
package metodos_UsoThis;

//Nota: this solo se puede usar dentro de la clase que estamos trabajando.
public class Aritmetica {
       //Atributos
    int a;
    int b;
    
    //Metodo no regresa ningun valor
    public void sumar(){
     int resultado = a + b;
        System.out.println("resultado = " + resultado);
        
    }
    
    //Metodo regresa un valor entero
    public int sumarConRetorno(){
     /*
      Este codigo tambien se puede utilizar:
        int resultado = a + b;
        return resultado;
     */
        return this.a + this.b;
    }
    
    public int sumarConArgumentos(int a , int b){
    /*
     con this, sabemos que a y b son atributos de la clase.
     
     el argumento a se asigna al atributo this.a, el cual en la clase PruebaAritmetica
     se crea un objeto llamado aritmetica1 haciendo referencia al atributo "a".
     */
        this.a = a;
        this.b = b;
        
        //return a + b; este codigo igual puede ser usado.
        return this.sumarConRetorno();
    }
}
