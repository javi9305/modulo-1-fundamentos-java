
//Programa realiza concatenacion de String y entero
public class claseconcatenacion {
    public static void main(String[] args) {
        
    /*¿Que es la concatenacion?
       es unir valores el cual deben ser de tipo String o char
    */
    
    //Declaracion de variables tipo String con valores asignados por el usuario
    var usuario = "Juan";
    var titulo = "Ingeniero";
    
    //Concatenacion de 2 variables y asignacion a una nueva variable para imprimir en consola
    var union = titulo + " " + usuario;
        System.out.println("union = " + union);
        
    //Declaracion de variables tipo entero con valores asignados por el usuario
     var i = 3;
     var j = 4;
     
        System.out.println(i + j); //se realiza la suma de numeros.
        System.out.println(i + j + usuario);//Evaluacion de izq a der y posteriormente realiza la suma y luego se concatena el valor de la cadena.
        System.out.println(usuario + i + j);//Contexto cadena, todo es una cadena es decir todo lo toma como una cadena.
        System.out.println(usuario + (i + j ) );//uso de parentesis modifican la prioridad en la evaluacion.
     
    }
}
