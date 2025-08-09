
package com.mundopc;


public class Teclado extends DispositivoEntrada {
    
    //Atributos
    private final int idTeclado;
    private static int contadorTeclados;
    
    //Constructor recibe los argumentos del objeto teclado creado en la clase mundoPc
   public Teclado(String tipoEntrada,String marca){
     
       super(tipoEntrada,marca);//se pasan los argumentos recibidos a la clase Padre que es DispositivoEntrada
       this.idTeclado = ++Teclado.contadorTeclados;//se inicializa el idTeclado
   
       //se sobreescribe el metodo toString para mostrar la informacion del Teclado y la informacion de la clase padre usando super.
   
   
   }

    @Override
    public String toString() {
               return "Teclado{" + "idTeclado=" + idTeclado + ", " + super.toString() +'}';
    }



}
