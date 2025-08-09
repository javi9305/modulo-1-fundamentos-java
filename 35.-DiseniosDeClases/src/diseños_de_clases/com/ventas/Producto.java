
package diseños_de_clases.com.ventas;

public class Producto {
    private final int idProducto;//agregando final no se podra modificar el idProducto.
    private String nombre;
    private double precio;
    private static int contadorProductos;
    
    //Se encargara de inicializar el atributo idProducto.
    private Producto(){
      //estamos incrementando contadorProductos.por cada objeto que se cree tendremos un nuevo identificador.  
      this.idProducto = ++Producto.contadorProductos;  
    }
         
    //Constructor
    public Producto(String nombre, double precio){
     this();//llamada al constructor vacio.
     this.nombre = nombre;
     this.precio = precio;
    
    }
    
    //idProducto
    public int getidProducto(){
    
        return idProducto;
    }
    //Nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //Precio
    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
//Imprime el estado del objeto(atributos)
    @Override
    public String toString() {
        return "Producto{" + "idProducto=" + idProducto + ", nombre=" + nombre + ", precio=" + precio + '}';
    }

 
    
    
}
