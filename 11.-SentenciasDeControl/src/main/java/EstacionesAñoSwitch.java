
import java.util.Scanner;


public class EstacionesAñoSwitch {
    public static void main(String[] args) {
        System.out.println("Proporcione el mes");
        
        //Objeto de tipo Scanner para escribir en consola
        Scanner consola = new Scanner(System.in);
        var mes = Integer.parseInt(consola.nextLine());
        
        var estacion = "Estacion desconocida";
        /*el numero de mes otorgado por el usuario se verifica con el switch,
          hasta encontrar el mes que el usuario escribio y dependiendo
          el caso se imprimira la cadena
          */    
        
        switch(mes){
            case 1:
            case 2:
            case 12:
                estacion = "Invierno";
            break;
            
            case 3:
            case 4:
            case 5:
                estacion = "Primavera";
            break;
                
            case 6:
            case 7:
            case 8:
                estacion = "Verano";
            break;
            
            case 9:
            case 10:
            case 11:
                estacion = "Otonio";
            break;
                
        }
        System.out.println("estacion = " + estacion);
}
    
}
