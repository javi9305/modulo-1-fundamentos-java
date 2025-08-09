
public class Aritmetica {
    public static void main(String[] args) {
        //Declaracion de variables de tipo Int
        int a = 3, b = 2;
        
        //Suma de a + b asignando la suma a una variable llamada resultado
        var resultado = a + b;
        
        //Impresion de los resultados:
        //Suma
        System.out.println("Resultado de la suma = " + resultado);
        
        //Resta
        resultado = a - b;
        System.out.println("Resultado de la resta = " + resultado);
        
        //Multiplicacion
        resultado = a * b;
        System.out.println("Resultado de la multiplicacion = " + resultado);
        
        //Division
        resultado = a / b;
        System.out.println("Resultado de la division = " + resultado);
    
        //Modulo(es el residuo de la division)
        resultado = a % b;
        System.out.println("Resultado de modulo = " + resultado);
        
        //Utilizando el operador modulo para verificar si un numero es par o impar
        //Si el residuo es 0, entrara al if ya que es verdadero 
        if(a % b == 0){
            System.out.println("Es un numero par");
        }
        //De lo contrario sera falso
        else{
            System.out.println("Es un numero impar");
        }
    }
}
