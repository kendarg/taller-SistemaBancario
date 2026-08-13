package Banco;

public class CuentaInversion extends CuentaBancaria{
    double tasaAnual;
    int plazoMeses;
    double penalizacionRetiroAnticipado; // Primeraves que veo que penalizan por pagar antes

    public CuentaInversion(String numreoCuenta, String titular, double saldo, double tasaAnual, int plazoMeses, double penalizacionRetiroAnticipado) {
        super(numreoCuenta, titular, saldo);
        this.tasaAnual = tasaAnual;
        this.plazoMeses = plazoMeses;
        this.penalizacionRetiroAnticipado = penalizacionRetiroAnticipado;
    }

    @Override
    public String describir() {
        return super.describir() + "\nPlazos: " + plazoMeses +" Mese"+ "\nTasa anual: " + tasaAnual;
    }

    @Override
    public double calcularComision() {
        return penalizacionRetiroAnticipado; // ya entendi porque la penalizacion jajaja
    }

    @Override
    public void realizarRetiro(double monto) {
        double saldoActual = getSaldo();
        setSaldo(saldoActual - monto - penalizacionRetiroAnticipado);
    }
    public double calcularComision(int mesesTranscurridos){
        if(mesesTranscurridos >= plazoMeses){
            return 0.0;
        }else {
            return penalizacionRetiroAnticipado;
        }
    }
}
