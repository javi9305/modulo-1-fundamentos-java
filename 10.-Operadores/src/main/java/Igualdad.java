
public class Igualdad {
    public static void main(String[] args) {
        //Declaracion de variables
          var a = 3;
          var b = 2;
          
          /*
            Se evalua la expresion dentro del parentesis y si
            es verdadero se guarda en la variable c.
          */
          var c = (a == b);
          System.out.println("c = " + c);//resultado de c es false
          
          /*
          Se evalua la expresion: a es diferente de b
          si es verdadero se guarda en la variable c.
          */
          
          var d = a != b;
          
          
          //Cadenas con signo de igualdad
          /*
          Cuando colocamos la palabra hola en ambas cadenas:
          cadena y cadena 2, el resultado de la variable e
          sera true. ¿por que sucede esto?
          esto se debe a que java para la cuestion de cadenas
          hace un cache de forma automatica, por lo que al
          no usar new, se crea la cadena en la ZONA DE CACHE
          DE LA MEMORIA HEAP, entonces es normal que si es la misma
          cadena tome en esa zona de cache la misma referencia de 
          la cadena, por eso da true
          */
          
          var cadena = "hola";
          var cadena2 = "hola";
          
          var e = cadena == cadena2; //Compara referencia de objetos, no el contenido de cadena y cadena2
          System.out.println("e = " + e);//Resultado true
           
          //Comparacion de cadenas con equals(compara contenido si una cadena es igual a otra)
          var f = cadena.equals(cadena2);
          System.out.println("f = " + f);
    }
}
