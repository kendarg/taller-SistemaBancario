package Banco;

public class CuentaCorriente extends CuentaBancaria {
    double comisionPorTransaccion;
    double limiteSobregiro;

    public CuentaCorriente(String numreoCuenta, String titular, double saldo, double comisionPorTransaccion, double limiteSobregiro) {
        super(numreoCuenta, titular, saldo);
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSobregiro = limiteSobregiro;
    }

    @Override
    public String describir() {
        return super.describir() + "\nComision Por Transaccion: $" + comisionPorTransaccion;
    }

    @Override
    public double calcularComision() {
        return comisionPorTransaccion;
    }
    public void realizarRetiro(double monto){
        double resultadoSaldo = getSaldo() - monto - comisionPorTransaccion;
        if(resultadoSaldo < limiteSobregiro){
            System.out.println("El Retiro no es Posible");
        }else {
            setSaldo(resultadoSaldo);
        }
    }
}
