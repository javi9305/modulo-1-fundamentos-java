
package Dominio;


public class Persona {
//Atributos
//Cuando ponemos en privados los atributos, estos se encapsulan
private String nombre;
private double sueldo;
private boolean eliminado;

//Constructor recibe 3 argumentos
public Persona(String nombre, double sueldo, boolean eliminado){
 //Inicializando los atributos con los argumentos recibidos
 this.nombre = nombre;
 this.sueldo = sueldo;
 this.eliminado = eliminado;
 
}

//getter y setter 
public String getNombre(){
   return this.nombre;
}

public void setNombre(String nombre){
 this.nombre = nombre;
}

public double getSueldo(){
 return this.sueldo;
}

public void setSueldo(double sueldo){
 this.sueldo = sueldo;
}
//se usa is debido a que el tipo booleano es mas bien una pregunta: ¿es eliminado?
public boolean isEliminado(){
 return this.eliminado;
}

public void setEliminado(boolean eliminado){
 this.eliminado = eliminado;
}
/*
- Convierte a cadena cada uno de los atributos de la clase
- indica al compilador que se esta sobreescribiendo el metodo,
  ya que este metodo ya existe definido dentro de otra clase
  que es la clase Object.

*/
//
@Override
    public String toString() {
//retornamos cadena
        return "Persona [nombre: " + this.nombre
                + ", Sueldo: " + this.sueldo
                + ", eliminado:" + this.eliminado + "]";

    }
}
