    public class Banco {
    String titular;
    String numero_cuenta;
    Integer saldo;

    public Banco(String titular, String numero_cuneta, Integer saldo) {
        this.titular = titular;
        this.numero_cuenta = numero_cuneta;
        this.saldo = saldo;
    }
    public void mostrarInfo() {
        System.out.println("Titular: " + titular);
        System.out.println("Numero de cuenta: " + numero_cuenta);
        System.out.println("Saldo: " + saldo);
    }
    public void depositar(Integer monto) {
        saldo += monto;
        System.out.println("Deposito realizado. Nuevo saldo: " + saldo + " el nombre del titular es: " + titular);
    }
    public void retirar(Integer monto) {
        if (monto > saldo) {
            System.out.println("Saldo insuficiente. El saldo actual es: " + saldo);
        } else {
            saldo -= monto;
            System.out.println("Retiro realizado. Nuevo saldo: " + saldo + " el nombre del titular es: " + titular);
        }
    }
    public void transferir(Banco cuentaDestino, Integer monto) {
        if (monto > saldo) {
            System.out.println("Saldo insuficiente para transferir. El saldo actual es: " + saldo);
        } else {
            saldo -= monto;
            cuentaDestino.saldo += monto;
            System.out.println("Transferencia realizada. Nuevo saldo: " + saldo + " el nombre del titular es: " + titular);
        }
    }
    public static void main(String[] args) {
        Banco erick = new Banco("Erick", "123456789", 1000);
        Banco juan = new Banco("Juan", "987654321", 500);

        erick.mostrarInfo();
        System.out.println();
        juan.mostrarInfo();
        System.out.println();
        erick.depositar(200);
        System.out.println();
        juan.depositar(300);
        System.out.println();
        erick.retirar(1500);
        System.out.println();
        juan.retirar(200);
        System.out.println();
        erick.transferir(juan, 500);
        System.out.println();
        erick.mostrarInfo();
        System.out.println();
        juan.mostrarInfo();

    }
}