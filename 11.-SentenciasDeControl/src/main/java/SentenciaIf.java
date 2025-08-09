
public class SentenciaIf {
    public static void main(String[] args) {
       //Variable tipo boolean 
       var condicion = true;
       
       //si la condicion es true imprime el texto dentro del if
       if(condicion){
           System.out.println("Condicion verdadera");
       }
       //De lo contrario
       else{
           System.out.println("Condicion falsa");
       }
       
       //Variable tipo entero
       var numero = 4;
       var numeroTexto = "Numero desconocido";
       
       //Verifica el numero hasta que la condicion se cumpla
       if(numero == 1){
       
           numeroTexto = "Numero uno";
       }
       else if(numero ==2){
          
           numeroTexto = "Numero dos";
       }
       
       else if(numero == 3){
           numeroTexto = "Numero tres";
       }
       
       else if(numero == 4){
           numeroTexto = "Numero cuatro";
       }
       
        System.out.println("numeroTexto = " + numeroTexto);
       
    }
    
}
