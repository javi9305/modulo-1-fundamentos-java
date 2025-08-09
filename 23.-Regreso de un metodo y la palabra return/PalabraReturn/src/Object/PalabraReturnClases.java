
package Object;


public class PalabraReturnClases {
    public static void main(String[] args) {
        Suma s = creaObjetoSuma();
        System.out.println("Resultado de llamar el metodo sumar: " + s.sumar());
     
    }
    //Creacion del objeto de forma indirecta
    private static Suma creaObjetoSuma(){
     Suma suma = new Suma(4,6);
     /*Regresamos una referencia del objeto y esa referencia
      se le asigna a la variable s que se encuentra en el metodo main*/
     return suma;
    }
}


class Suma{

    int a;
    int b;

    public Suma(int a, int b){
     this.a = a;
     this.b = b;
    }
    
    public int sumar(){
     return this.a + this.b;
    }
}
