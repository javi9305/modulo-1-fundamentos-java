 
package test;

import domain.Cliente;
import java.util.Date;
import domain.Empleado;

public class TestHerencia {
    public static void main(String[] args) {
      //        Empleado empleado1 = new Empleado("juan",5000.0);
//        System.out.println("empleado1 = " + empleado1);
        
        var fecha = new Date();
        Cliente cliente1 = new Cliente(fecha,true,"Lorena",'f',24,"Av.aviacion #234");
        System.out.println("cliente1 = " + cliente1);  
    }
}
