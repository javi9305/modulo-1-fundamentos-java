
package com.mundopc;


public class DispositivoEntrada {
    //Atributos
    private String tipoEntrada;
    private String marca;
    
    //Constructor que recibie los argumentos por medio de la palabra super que se encuentra en la clase Raton y Teclado
    public DispositivoEntrada(String tipoEntrada,String marca){
    
    //se inicializan los atributos de la clase con los argumentos recibidos
    this.tipoEntrada = tipoEntrada;
    this.marca = marca;
    
    }

    //getter y setter
    public String getTipoEntrada() {
        return tipoEntrada;
    }

    public void setTipoEntrada(String tipoEntrada) {
        this.tipoEntrada = tipoEntrada;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    //sobreescribo el metodo toString para mostrar informacion de esta clase

    @Override
    public String toString() {
        return "DispositivoEntrada{" + "tipoEntrada=" + tipoEntrada + ", marca=" + marca + '}';
    }
    
    
}
