
package AgregacionYComposicionCelular;


public class Main {
       public static void main(String[] args) {
        //Creo un Objeto llamado cel de tipo SmarthPhone
        SmartPhone cel = new SmartPhone("A10PRO",3400,"Samsung");
        //Creo 2 Objetos de tipo Chip donde le paso 2 argumentos.
        Chip entel = new Chip("Entel",93821911);
        Chip tigo = new Chip("Tigo",3342222);
        
        //Objeto cel invoca al metodo agregarChip.
        cel.agregarChip(entel);
        cel.agregarChip(tigo);
        //Objeto cel invoca al metodo mostrar.
        cel.mostrar();
       }
}
