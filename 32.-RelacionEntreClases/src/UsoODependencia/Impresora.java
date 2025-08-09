
package UsoODependencia;


public class Impresora {
  private boolean estaEncendida;

public void encender(){
 estaEncendida = true;
}  

public void imprimir(Documento doc){ //Aqui esta la dependencia, ya que recibe un objeto de tipo Documento
    if(estaEncendida){
        System.out.println("Imprimiendo doc " + doc.getTitulo());
        System.out.println("****************");
        System.out.println(doc.getCuerpo());
        System.out.println("****************");
    }
    else{
        System.out.println("impresora apagada!");
    }
   } 


}
