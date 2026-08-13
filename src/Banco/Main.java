package Banco;
public  class Main {
public static void main(String[] args){
    CuentaBancaria c1 = new CuentaAhorros("10001", "Esteban Real", 1000000.0,0.5,500000.0);
    CuentaBancaria c2 = new CuentaCorriente("1002","Kendarg Lopez",800000.0,5000.0,300000.0);
    CuentaBancaria c3 = new CuentaInversion("1003","Luciana Luna",2000000.0,8.0,12,500000.0);

    CuentaBancaria[] c ={c1,c2,c3};
    for (CuentaBancaria cuenta : c){
        System.out.println(cuenta.describir());
    }
    System.out.println("----------------------");

    for (CuentaBancaria cuenta : c){
        cuenta.calcularComision();
    }
    System.out.println("----------------------");
    for (CuentaBancaria cuenta : c){
        cuenta.realizarRetiro(5000000.0);
        System.out.println("Saldo actual: " + cuenta.getSaldo());
    }
}
}