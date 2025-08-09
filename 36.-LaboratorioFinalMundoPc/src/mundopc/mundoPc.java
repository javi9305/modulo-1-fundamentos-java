
package mundopc;

import com.mundopc.*;

public class mundoPc {
    public static void main(String[] args) {
        //Objetos Monitor,Raton y Teclado
        Monitor monitorHp = new Monitor("HP",13);
        Teclado tecladoHp = new Teclado("bluetooh","Hp");
        Raton ratonHp = new Raton("bluetooh","Hp");
        
        //Objeto computadora pasando argumentos el nombre de la computadora y los objetos monitor,teclado y raton
        Computadora computadoraHp = new Computadora("ComputadoraHp",monitorHp,tecladoHp,ratonHp);
   
        //Objetos Monitor,Raton y Teclado.
        Monitor monitorGamer = new Monitor("GAMER",13);
        Teclado tecladoGamer = new Teclado("bluetooh","Gamer");
        Raton ratonGamer = new Raton("bluetooh","Gamer");
        
        //segundo objeto computadora pasando argumentos el nombre de la computadora y los objetos monitor,teclado y raton
        Computadora computadoraGamer = new Computadora("ComputadoraGamer",monitorGamer,tecladoHp,ratonGamer);
    
        //Objeto Orden
        Orden orden1 = new Orden();
        
        //Con el metodo de la clase Orden agrego la computadora
        orden1.agregarComputadora(computadoraHp);
        orden1.agregarComputadora(computadoraGamer);
        
        //muestro la informacion de la orden 1
        orden1.mostrarOrden();
    
    }
}
