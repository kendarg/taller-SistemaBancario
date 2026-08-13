package Banco;

public class CuentaBancaria {
    private String numreoCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria() {
    };

    public CuentaBancaria(String numreoCuenta, String titular, double saldo) {
        this.numreoCuenta = numreoCuenta;
        this.titular = titular;
        this.saldo = saldo;
    };
    //Getters
    public String getNumreoCuenta() {
        return this.numreoCuenta;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }
    //Setters
        //Protegido
    protected void setSaldo(double nuevoSaldo){
        this.saldo = nuevoSaldo;
    }
    //Describir
    public String describir(){
        return "Cuenta: " + this.numreoCuenta + "\nTitular: " + this.titular + "\nSaldo: $" + this.saldo;
    }
    //Comision
    public double calcularComision(){
        return 0.0;
    }
    public void realizarRetiro(double monto){
        setSaldo(getSaldo() - monto);
    }


}
