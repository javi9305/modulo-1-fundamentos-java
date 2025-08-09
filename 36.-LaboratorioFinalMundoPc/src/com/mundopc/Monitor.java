
package com.mundopc;


public class Monitor {
    //Atributos
    private final int idMonitor;
    private String marca;
    private double tamanio;
    private static int contadorMonitores;
    
    //Constructor que inicializa el idMonitor
    private Monitor(){
     this.idMonitor = ++Monitor.contadorMonitores;
    }
    //Constructor que recibe argumentos marca y tamanio desde la clase Mundopc e inicializa los atributos de la clase.

    public Monitor(String marca, double tamanio) {
       this();//llama al constructor que inicializa el idMonitor
        this.marca = marca;
        this.tamanio = tamanio;
    }
    
    //Getter y Setter
    public int getIdMonitor() {
        return this.idMonitor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTamanio() {
        return tamanio;
    }

    public void setTamanio(double tamanio) {
        this.tamanio = tamanio;
    }
/*
Sobreescribo el metodo toString para mostrar la informacion de esta clase    
*/
    @Override
    public String toString() {
        return "Monitor{" + "idMonitor=" + idMonitor + ", marca=" + marca + ", tamanio=" + tamanio + '}';
    }



}
