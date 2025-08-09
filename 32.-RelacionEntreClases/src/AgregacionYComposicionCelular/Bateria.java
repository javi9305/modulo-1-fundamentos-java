
package AgregacionYComposicionCelular;


public class Bateria {
    //Atributos
    private int Mah;
    private String marca;
    
    //Constructor recibiendo 2 argumentos

    public Bateria(int Mah, String marca) {
        //Asignando argumentos
        this.Mah = Mah;
        this.marca = marca;
    }
    
    public void mostrar(){
        System.out.println("Cantidad de mah: " + Mah);
        System.out.println("Marca: " + marca);
        
    }
}
