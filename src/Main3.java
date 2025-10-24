public class Main3 {
    public static void main(String[] args) {
        System.out.println("---- Prueba de Empleados ----");

        Empleado empleado = new Empleado("Juan", "Pérez", "Desarrollador");
        EmpleadoRH empleadoRH = new EmpleadoRH("María", "González");

        System.out.println("Empleado normal:");
        empleado.trabajar();
        System.out.println("Salario mensual: $" + empleado.calcularSalario());

        System.out.println("\nEmpleado de RH:");
        empleadoRH.trabajar();
        System.out.println("Salario mensual: $" + empleadoRH.calcularSalario());
        empleadoRH.contratarEmpleado();
    }
}
