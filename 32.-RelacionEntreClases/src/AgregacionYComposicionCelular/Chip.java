
package AgregacionYComposicionCelular;


public class Chip {
  //Atributos
    private String empresa;
    private int numero;
    
    //Constructor con 2 argumentos

    public Chip(String empresa, int numero) {
        this.empresa = empresa;
        this.numero = numero;
    }
    
    public void mostrar(){
        System.out.println("Empresa: " + empresa);
        System.out.println("Numero de cel: " + numero);
    
    }
}
