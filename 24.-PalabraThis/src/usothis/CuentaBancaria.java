
package usothis;


public class CuentaBancaria {
    private String ID;
    private String alias;
    private double saldo;

    public CuentaBancaria(String ID, String alias, double saldo) {
       setID(ID);
       setAlias(alias);
       setSaldo(saldo);
    }

    
     public CuentaBancaria(String ID, double saldo) {
        this("Alias por defecto",ID,saldo);
    }

    public String getID() {
        return ID;
    }

    private void setID(String ID) {
        this.ID = ID;
    }

    public String getAlias() {
        return alias;
    }

    private void setAlias(String alias) {
        this.alias = alias;
    }

    public double getSaldo() {
        return saldo;
    }

    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
 
    
    public void mostrarDatos(){
        System.out.println(this); //uso de this
        System.out.println(ID + " " + alias + " " + saldo);
    }
    
    
    
    
    
    
}
