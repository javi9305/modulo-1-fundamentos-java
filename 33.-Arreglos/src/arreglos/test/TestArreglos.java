
package arreglos.test;


public class TestArreglos {
    public static void main(String[] args) {
       /*
        lado izquierdo : variable de tipo arreglo
        lado derecho: se esta instanciando un objeto de tipo arreglo
        
        utilizamos la palabra reservada new ya que los arreglos son un tipo Object,
        al final un arreglo hereda de la clase object.
        */ 
       
       int edades[] = new int[3];
        System.out.println("edades = " + edades);
       //modificando arreglo
       edades[0] = 10;
       edades[1] = 3;
       edades[2] = 2;
       
       System.out.println("edades 0 = " + edades[0] );
        System.out.println("edades 1 = " + edades[1] );
        System.out.println("edades 2 = " + edades[2] );
        
        for (int i = 0; i < edades.length; i++) {
            System.out.println("Edades elemento " + i + ": " + edades[i]);
        }
        
        String frutas[] = {"Naranja,","Platano","Uva"};
        for (int i = 0; i < frutas.length; i++) {
            System.out.println("frutas = " + frutas[i]);
        }
    }
}
