public class Cuenta {
    protected double saldo;

    public Cuenta() {
        this.saldo = 0.0;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito realizado. Nuevo saldo: $" + saldo);
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && saldo >= monto) {
            saldo -= monto;
            System.out.println("Retiro realizado. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
}

