
package com.mundopc;


public class Orden {
    private int idOrden;
    private Computadora computadoras[]; //Arreglo de tipo Computadora
    
    private static int ContadorOrdenes;
    private int contadorComputadoras;//contara cuantas computadoras han sido agregadas
    private final static int MAX_COMPUTADORAS = 10;
    
    public Orden(){
    this.idOrden = ++Orden.ContadorOrdenes;//inicializo idOrden
    this.computadoras = new Computadora[MAX_COMPUTADORAS];//inicializo arreglo con 10 elementos
    
    }

//Metodo que agrega las computadoras a una orden
    public void agregarComputadora(Computadora computadora) {//Recibe un objeto de tipo computadora desde la clase mundoPc

        //Contara cuantas computadoras han sido agregadas para que no exceda el limite
        if (this.contadorComputadoras < Orden.MAX_COMPUTADORAS) {

            this.computadoras[this.contadorComputadoras++] = computadora; //Se asigna el objeto(o referencia) al arreglo
        } else {
            System.out.println("Se ha superado el maximo de productos: " + Orden.MAX_COMPUTADORAS);
        }

    }

//Metodo que muestra las ordenes Agregadas
    public void mostrarOrden(){
    
        System.out.println("Id Orden: " + this.idOrden);
        System.out.println("Computadoras de la Orden #: " + this.idOrden);
        
        /*Ciclo for que recorre el arreglo mostrando las computadoras que han sido
          agregadas junto con la clase raton,teclado,monitor y dispositivo de entrada.
        */
        
        for (int i = 0; i < this.contadorComputadoras; i++) {
            System.out.println(this.computadoras[i]);
        }
    }

}
