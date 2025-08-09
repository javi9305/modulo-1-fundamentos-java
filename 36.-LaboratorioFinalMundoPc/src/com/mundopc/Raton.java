
package com.mundopc;


public class Raton extends DispositivoEntrada {
    //Atributos
    private final int idRaton;
    private static int contadorRatones;
    
    //el constructor recibe los argumentos del objeto teclado creado en la clase mundopc
public Raton(String tipoEntrada,String marca){

super(tipoEntrada,marca);//se pasan los argumentos recibidos a la clase padre que es la clase DispositivoEntrada
this.idRaton = ++Raton.contadorRatones;//se inicializa el idRaton
}

//Se sobreescribe el metodo ToString para mostrar la informacion de la clase Raton y la informacion de la clase Padre que es la clase DispotivoEntrada usando Super
    @Override
    public String toString() {
        return "Raton{" + "idRaton=" + idRaton + ", " + super.toString() +'}';
    }
   



}
