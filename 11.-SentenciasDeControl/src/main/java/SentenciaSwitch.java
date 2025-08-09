
public class SentenciaSwitch {
    public static void main(String[] args) {
        
        var numero = 2;
        var numeroTexto = "valor desconocido";
        
        //Switch evalua el numero segun los casos.
        switch(numero){
            case 1:
                numeroTexto = "Numero uno";
                break;//rompe el caso para que no continue con los demas casos
           
            case 2:
                numeroTexto = "Numero dos";
                break;
            case 3:
                numeroTexto = "Numero tres";
                break;
        
            case 4:
                numeroTexto = "Numero cuatro";
                break;
            
            default:
                numeroTexto = "Caso no encontrado";
        }
        
        System.out.println("numeroTexto = " + numeroTexto);
    }
}
