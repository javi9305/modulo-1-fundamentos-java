
package Asociacion;


public class Principal {
    public static void main(String[] args) {
        
        Dinero dinero = new Dinero();
        Cliente juan = new Cliente();
        
        juan.setNombre("Juan perez");
        
        Cuenta cc = new Cuenta(dinero,juan,500,"16/12/2023");
        cc.ingresar(200);
        juan.setCuenta(cc);
    }
}
