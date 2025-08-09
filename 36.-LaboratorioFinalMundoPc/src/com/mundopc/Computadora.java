
package com.mundopc;


public class Computadora {
    //Atributos
    private final int idComputadora;
    private String nombre;
    private Monitor monitor;
    private Teclado teclado;
    private Raton raton;
    private static int contadorComputadora;
    
    //Constructor que inicializa el idComputadora
    private Computadora(){
    
        this.idComputadora = ++Computadora.contadorComputadora;
    }
    
    /*Constructor que recibe argumentos: Nombre, Monitor,Teclado y Raton
      desde la clase mundopc e inicializa los atributos de la clase.
    */

    public Computadora(String nombre, Monitor monitor, Teclado teclado, Raton raton) {
        this();//llama al constructor que inicializa idComputadora.
       
        this.nombre = nombre;
        this.monitor = monitor;
        this.teclado = teclado;
        this.raton = raton;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Monitor getMonitor() {
        return monitor;
    }

    public void setMonitor(Monitor monitor) {
        this.monitor = monitor;
    }

    public Teclado getTeclado() {
        return teclado;
    }

    public void setTeclado(Teclado teclado) {
        this.teclado = teclado;
    }

    public Raton getRaton() {
        return raton;
    }

    public void setRaton(Raton raton) {
        this.raton = raton;
    }

  
    /*
    sobreescribo el metodo toString para mostrar la informacion que contiene
    el objeto computadora.
    
    Cuando se mande a imprimir los objetos de tipo Computadora internamente
    la clase monitor,raton y teclado mandara a llamar su metodo toString.
    
    monitor.toString,raton.toString y teclado.toString, asi se llama internamente
    */

    @Override
    public String toString() {
        return "Computadora{" + "idComputadora=" + idComputadora +
                ", nombre=" + nombre + 
                ", monitor=" + monitor + 
                ", teclado=" + teclado + 
                ", raton=" + raton + '}';
    }
    
    
    
    
}
