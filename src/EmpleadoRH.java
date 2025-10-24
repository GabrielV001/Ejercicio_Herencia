public class EmpleadoRH extends Empleado {
    public EmpleadoRH(String nombre, String apellidos) {
        super(nombre, apellidos, "Recursos Humanos");
    }

    public void contratarEmpleado() {
        System.out.println("Empleado contratado por " + nombre);
    }
}