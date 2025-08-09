
package AgregacionYComposicionCelular;


public class SmartPhone {
  //Atributos
    private String modelo;
    private Bateria bateria; //tipo Bateria
    private int numeroChips;
    private Chip[] chips; //Arreglo de tipo Chip
    
    
      //constructor

    public SmartPhone(String modelo, int cantMAh, String marcaBateria) { //Recibo un argumento de tipo String y los 2 argumentos de la clase Bateria
        this.modelo = modelo;
        
        this.bateria = new Bateria(cantMAh, marcaBateria); //Creo objeto de tipo bateria
        this.numeroChips = 0; //inicializo en 0.
        
        this.chips = new Chip[2]; //Creo un arreglo de tipo Chip
    }
    public void mostrar(){
        System.out.println("Modelo: " +modelo);
        bateria.mostrar();
        System.out.println("Nro Chips:" + numeroChips);
        
        for (int i = 0; i < numeroChips; i++) {
            chips[i].mostrar();
        }
    }
    
    public void agregarChip(Chip nuevoChip){
       if(numeroChips < 2){
        chips[numeroChips] = nuevoChip;
        numeroChips++;
       }
    
    }
}
