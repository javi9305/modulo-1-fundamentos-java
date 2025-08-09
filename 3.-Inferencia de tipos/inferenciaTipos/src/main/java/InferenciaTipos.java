
public class InferenciaTipos {

/**
 * Nota: A partir de la version 10 de java se usa la palabra reservada var, en
 *       vez de usar el tipo de dato definito(int,double etc)  para que java 
 *       infiera el tipo de datos que estamos utilizando. 
 * 
 **/
    
    public static void main(String[] args) {
       
       int variableEntera = 10; //el valor de 10, se conoce como literal y tambien tiene un tipo en este caso es de tipo int
        
       //var - Inferencia de tipos en Java
       var miVariableEntera2 = 19; //var simplica la definicion de variables
        System.out.println(miVariableEntera2); //control + espacio para mostrar sugerencias
        
        var miVariableCadena2 = "Nueva Cadena"; //Asigno una cadena a una variable la cual sabra que es una cadena.
        System.out.println("miVariableCadena2 = " + miVariableCadena2);//Concadena un texto junto con la variable.
        
        
        //Reglas para definir una variable en java
        
        //Valores no permitidos: 1mivariable=3(numeros al inicio de la variable), #miVariable=2(caracteres especiales al inicio de la variable)
        
        //Valores permitidos en el nombre de variables
        var miVariable = 1;
        var _miVariable = 3;
        var $miVariable = 2;
        //var áVariable = 10; es posible usar pero no se recomienda utilizar porque se puede tener problemas por el juego de caracteres que estamos utilizando
      
        
    }
}
