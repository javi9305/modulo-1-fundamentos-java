
package domain;

import java.util.Date;


public class Cliente extends Persona{
    /*
    Se usa private porque la clase cliente no tendra clases hijas, por eso no se usa protected en los atributos.
    */
    
    //atributos privados de clase
    private int idCliente;
    Date fechaRegistro;
    boolean vip;
    /*
    Variable estatica que sirve para contar
    un cliente por cada objeto creado.
    */
    private static int contadorCliente;
    
    
    
    /*
    Contructor Cliente recibiendo 6 argumentos del objeto creado llamado cliente1
    desde la clase TestHerencia
    */
    public Cliente(Date fechaRegistro, boolean vip,String nombre,
            char genero, int edad,String direccion){
    
    /*Con super accedo al constructor de la clase Padre en este caso
        la clase Persona, pasando los argumentos correspondientes*/
    super(nombre, genero, edad, direccion);
    
    //Inicializando los atributos
    this.fechaRegistro = fechaRegistro;
    this.vip = vip;
    this.idCliente = ++Cliente.contadorCliente;//inicializa idCliente ya con el valor incrementado.
    
    }
    
    
    //Metodos getter y setter

    public int getIdCliente() {
        return idCliente;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    /*
    Vamos a sobreescribir el comportamiento heredado de la clase Padre, es decir
    la clase Persona, ya no se llamara directamente el metodo toString de la clase
    Persona sino que ahora dentro de la clase hija, es decir la Clase Cliente se
    sobreescribira el comportamiento heredado de la clase padre es decir la clase Persona.
    
    */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente{");
        sb.append("idCliente=").append(idCliente);
        sb.append(", fechaRegistro=").append(fechaRegistro);
        sb.append(", vip=").append(vip);
        sb.append(",").append(super.toString());
        sb.append('}');
        return sb.toString();
    }

 
    
}
