package Banco;

public class CuentaAhorros extends CuentaBancaria{
    double tasaInteresMensual;
    double saldoMinimo;
    //Contructor heredado
    public CuentaAhorros(String numreoCuenta, String titular, double saldo, double tasaInteresMensual, double saldoMinimo) {
        super(numreoCuenta, titular, saldo);
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }
    //Sobre escritura

    @Override
    public String describir() {
        return super.describir() + "\n Tasa Mensual: " + tasaInteresMensual + "%";
    }

    @Override
    public double calcularComision() {
        if(this.getSaldo() >= this.saldoMinimo){
            return 0.0;
        }else{
            return 12000.0;
        }
    }
    //Sobrecarga
    public void realizarRetiro(double monto, boolean esUrgente){
        double saldoFinal = this.getSaldo() - monto;
        if(esUrgente && saldoFinal < this.saldoMinimo){
            double descontado = monto + 12000.0;
            this.setSaldo(this.getSaldo() - descontado);
        }else{
            this.setSaldo(this.getSaldo() - monto);
        }

    }
    public double caldularInteresDelMes(){
        return getSaldo() * tasaInteresMensual / 100;
    }
}
