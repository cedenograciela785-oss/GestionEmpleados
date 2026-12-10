/**
 * Empleado administrativo: recibe un bono fijo de $100 sobre su sueldo base.
 */
public class EmpleadoAdministrativo extends Empleado {

    private static final double BONO = 100.0;

    public EmpleadoAdministrativo(String codigo, String nombre, String cedula, double sueldoBase) {
        super(codigo, nombre, cedula, sueldoBase);
    }

    @Override
    public double calcularSueldo() {
        return getSueldoBase() + BONO;
    }

    @Override
    public String toString() {
        return "[Administrativo] " + super.toString()
                + String.format(" | Bono: $%.2f", BONO);
    }
}
