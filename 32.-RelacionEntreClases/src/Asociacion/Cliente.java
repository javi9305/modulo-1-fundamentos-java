
package Asociacion;


public class Cliente {
    private String nombre;
    private Cuenta cuenta; //Asociacion
   
    /**
    la asociacion es una relacion de tipo "tiene un"  porque la clase cliente
    tiene un atributo de tipo Cuenta
     
     */
    
    //Metodos getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }
    
    
}
