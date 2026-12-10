/**
 * Empleado por comisión: recibe el 5% de sus ventas mensuales
 * además de su sueldo base.
 */
public class EmpleadoComision extends Empleado {

    private static final double PORCENTAJE_COMISION = 0.05;

    private double ventasMensuales;

    public EmpleadoComision(String codigo, String nombre, String cedula,
                            double sueldoBase, double ventasMensuales) {
        super(codigo, nombre, cedula, sueldoBase);
        setVentasMensuales(ventasMensuales);
    }

    public double getVentasMensuales() {
        return ventasMensuales;
    }

    public void setVentasMensuales(double ventasMensuales) {
        if (ventasMensuales < 0) {
            throw new IllegalArgumentException("Las ventas mensuales no pueden ser negativas.");
        }
        this.ventasMensuales = ventasMensuales;
    }

    @Override
    public double calcularSueldo() {
        return getSueldoBase() + ventasMensuales * PORCENTAJE_COMISION;
    }

    @Override
    public String toString() {
        return "[Comisión] " + super.toString()
                + String.format(" | Ventas: $%.2f", ventasMensuales);
    }
}
