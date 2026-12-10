import java.util.ArrayList;
import java.util.List;

/**
 * Administra la colección de empleados. Gracias al polimorfismo,
 * la lista guarda objetos Empleado sin importar su tipo concreto.
 */
public class GestorEmpleados {

    private final List<Empleado> empleados = new ArrayList<>();

    public void agregar(Empleado empleado) {
        if (existeCodigo(empleado.getCodigo())) {
            throw new IllegalArgumentException("Ya existe un empleado con el código " + empleado.getCodigo() + ".");
        }
        empleados.add(empleado);
    }

    public boolean existeCodigo(String codigo) {
        for (Empleado e : empleados) {
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return true;
            }
        }
        return false;
    }

    public boolean estaVacio() {
        return empleados.isEmpty();
    }

    /** Muestra cada empleado con su sueldo calculado (llamada polimórfica). */
    public void mostrarTodos() {
        int i = 1;
        for (Empleado e : empleados) {
            System.out.println(i++ + ". " + e);
            System.out.printf("   Sueldo calculado: $%.2f%n", e.calcularSueldo());
        }
    }

    public double calcularNominaTotal() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularSueldo();
        }
        return total;
    }

    public int cantidad() {
        return empleados.size();
    }
}
