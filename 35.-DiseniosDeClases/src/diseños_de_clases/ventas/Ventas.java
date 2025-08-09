
package diseños_de_clases.ventas;

import diseños_de_clases.com.ventas.Orden;
import diseños_de_clases.com.ventas.Producto;
//Tambien se puede colocar asi: import diseños_de_clases.com.ventas.*

public class Ventas {
     public static void main(String[] args) {
        
        Producto producto = new Producto("camisa",50.00);
        Producto producto2 = new Producto("pantalon",100.00);
        
        Producto producto3 = new Producto("boxer",12.00);
        Producto producto4 = new Producto("short",30.00);
        
        Orden orden1 = new Orden();
        orden1.agregarProducto(producto);
        orden1.agregarProducto(producto2);
        orden1.mostrarOrden();
        
        Orden orden2 = new Orden();
        orden2.agregarProducto(producto3);
        orden2.agregarProducto(producto4);
        orden2.mostrarOrden();
        
    }
}
