
package diseños_de_clases.com.ventas;

public class Orden {
    private int idOrden;
    private Producto productos[];
    private static int contadorOrdenes;
    //para saber cuantos objetos de tipos productos se agregaron al arreglo productos
    private int contadorProductos;
    private static final int MAX_PRODUCTOS = 10; 
    
    
    public Orden(){
    
     this.idOrden = ++Orden.contadorOrdenes;
     this.productos = new Producto[Orden.MAX_PRODUCTOS];
    
    }
    
    //METODO AGREGAR PRODUCTO
    public void agregarProducto(Producto producto){
         //Verifica que no se pase del maximo de productos
        if(this.contadorProductos < Orden.MAX_PRODUCTOS){
          this.productos[this.contadorProductos++] = producto;
        
        }
        else{
        
            System.out.println("Se ha superado el maximo de productos:" + Orden.MAX_PRODUCTOS);
        }
       
   
    
    
    
    /*
Un array (arreglo) es una estructura de datos que contiene una colección de 
datos del  mismo tipo, estas son usadas como contenedores que almacenan uno o 
más datos relacionados, en lugar de declarar cada dato de manera independiente.


   */
    
}
    
  //METODO CALCULAR TOTAL
      public double calcularTotal(){
          double total = 0;
          
          for (int i = 0; i < contadorProductos; i++) {
              Producto producto = this.productos[i];
              total+= producto.getPrecio();//total = total + producto.getPrecio()
              //total+=this.productos[i].getPrecio(); forma mas corta.
             
          }
       
        return total;
      
    }
      
   //Mostrar Orden
      public void mostrarOrden(){
          System.out.println("ID Orden: " + this.idOrden);
          double totalOrden = this.calcularTotal();
          System.out.println("Total de la Orden: $" + totalOrden);
          System.out.println("Productos de la Orden: ");
          
          for (int i = 0; i < this.contadorProductos; i++) {
              System.out.println(this.productos[i]);
              
          }
      
      
      
      }
}


