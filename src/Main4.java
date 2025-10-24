public class Main4 {
    public static void main(String[] args) {
        System.out.println("---- Prueba de Cuentas ----");

        // Prueba de Cuenta normal
        System.out.println("Cuenta Normal:");
        Cuenta cuenta = new Cuenta();
        cuenta.depositar(500);
        cuenta.retirar(200);
        cuenta.retirar(400); // Debería mostrar saldo insuficiente

        // Prueba de Cuenta de Ahorros
        System.out.println("\nCuenta de Ahorros:");
        CuentaAhorros cuentaAhorros = new CuentaAhorros();
        cuentaAhorros.depositar(500);
        cuentaAhorros.retirar(350); // Debería mostrar error por saldo mínimo
        cuentaAhorros.retirar(200); // Debería permitir el retiro
        cuentaAhorros.retirar(150); // Debería mostrar error por saldo mínimo
    }
}
