//Programa que muestra el minimo y maximo de tipos primitivos.
public class Tipos_Primitivos {
    public static void main(String[] args) {
        
        /*
         Tipos Primitivos: Byte,Short,Int y Long
        */
        
        
        /*
         Byte
        
         si queremos asignar el valor 129 a la variable numeroByte,
         marcaria error ya que valor minimo de un byte es de 127.
        
         Se puede corregir el error realizando una conversion de
         entero a byte, ya que 129 es un valor entero,
         la conversion seria asi: (byte)129
        
         Al momento de imprimir la variable, no imprimiria
         el valor de 129 aunque se haya realizado la conversion
         debido a que esta fuera del rango establecido que en 
         este caso es 127 lo que soporta un tipo byte.
        */
        
        //Byte con B mayuscula es una clase
        //byte con b minuscula es un tipo de dato
        byte numeroByte = (byte)129;
        System.out.println("Valor byte: " + numeroByte);
        System.out.println("Valor minimo byte: " + Byte.MIN_VALUE);
        System.out.println("Valor maximo byte: " + Byte.MAX_VALUE);
        
        
        //Short
        short numeroShort = (short)32768;//este valor sobrepasa, el valor maximo que soporta el tipo Short
        System.out.println("numero Short = " + numeroShort);
        System.out.println("Valor minimo short " + Short.MIN_VALUE);
        System.out.println("Valor maximo short " + Short.MAX_VALUE);
        
        //Int
        //int numeroInt =2147483647; <-- no es necesario ponerle L ya que es el valor maximo de numero entero que permite.
        int numeroInt = (int) 2147483648L;//valor de tipo long, L significa long
        System.out.println("numero Int = " + numeroInt);
        System.out.println("Valor minimo int " + Integer.MIN_VALUE);
        System.out.println("Valor maximo int " + Integer.MAX_VALUE);
    
        //Long
        long numeroLong = 9223372036854775807L;
        System.out.println("numeroLong = " + numeroLong);
        System.out.println("Valor minimo long:" + Long.MIN_VALUE);
        System.out.println("Valor maximo long:" + Long.MAX_VALUE);
        
        
        //Float
         float numeroFloat = (float)10.0;//Por default el 10.0 es de tipo double.
         //float numeroFloat = 10.0F; F significa float
         System.out.println("numeroFloat = " + numeroFloat);
         System.out.println("Valor minimo tipo float: " + Float.MIN_VALUE);
         System.out.println("Valor minimo tipo float: " + Float.MAX_VALUE);
    
        //Double
         double numeroDouble = 10;
         System.out.println("numeroDouble = " + numeroDouble);
         System.out.println("Valor minimo tipo double: " + Double.MIN_VALUE);
         System.out.println("Valor minimo tipo double: " + Double.MIN_VALUE);
         
         //Char
         
          char miCaracter = 'a';
         System.out.println("miCaracter = " + miCaracter);
         
         char varChar = '\u0021'; //Valor unicode
         System.out.println("varChar = " + varChar);
         
         char varCharDecimal = 33; //valor decimal de unicode
         System.out.println("varCharDecimal = " + varCharDecimal);
         
         char varCharSimbolo = '!';
         System.out.println("varCharSimbolo = " + varCharSimbolo);
         
         //con Var
          var varChar1 = '\u0021';
         System.out.println("varChar1 = " + varChar1);
         
         var varCharDecimal2 = (char)33;//como es un numero entero var no lo toma como un char,por eso se hace la conversion
         System.out.println("varCharDecimal2 = " + varCharDecimal2);
         
         var varCharSimbolo3 = '!';
         System.out.println("varCharSimbolo3 = " + varCharSimbolo3);
         
         //boolean
          boolean varBoolean = true; //se le conoce como tipos banderas.
        System.out.println("varBoolean = " + varBoolean);

        if (varBoolean) {

            System.out.println("La bandera es verdadera");
        } else {
            System.out.println("La bandera es falsa");
        }
         //Algoritmo sencillo
        var edad = 30;
       // var esAdulto = edad >= 18; //var sabe que es un tipo booleano

        if (edad >= 18) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Eres menor de edad");
        }
    }
}
