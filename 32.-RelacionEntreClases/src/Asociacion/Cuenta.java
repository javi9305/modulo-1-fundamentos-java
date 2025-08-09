
package Asociacion;


public class Cuenta {
    private Dinero balance; //Asociacion
    private Cliente titular;//Asociacion
    private double limite;
    private String fecha;

    //constructor
    public Cuenta(Dinero balance, Cliente titular, double limite, String fecha) {
        this.balance = balance;
        this.titular = titular;
        this.limite = limite;
        this.fecha = fecha;
    }

    //getters y setters
    public Dinero getBalance() {
        return balance;
    }

    public void setBalance(Dinero balance) {
        this.balance = balance;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    //Metodos
    public void ingresar(double monto){
    balance.ingresar(monto);
    }
    
    public void retirar(double monto){
    balance.ingresar(monto * -1);
    }
}
