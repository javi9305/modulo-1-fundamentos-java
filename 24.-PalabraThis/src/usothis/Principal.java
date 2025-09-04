
package usothis;


 
public class Principal {
    public static void main(String[] args) {
        CuentaBancaria cb = new CuentaBancaria("2311","miAlias",2000);
        CuentaBancaria cb2 = new CuentaBancaria("3231",1000);
        cb.mostrarDatos();
        cb2.mostrarDatos();
        
        System.out.println(cb);
    }
    
}
