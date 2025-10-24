public class CuentaAhorros extends Cuenta {
    @Override
    public void retirar(double monto) {
        if (saldo < 100) {
            System.out.println("No se puede realizar el retiro. El saldo debe ser mayor a $100");
            return;
        }

        if ((saldo - monto) < 100) {
            System.out.println("No se puede realizar el retiro. El saldo resultante sería menor a $100");
            return;
        }

        super.retirar(monto);
    }
}