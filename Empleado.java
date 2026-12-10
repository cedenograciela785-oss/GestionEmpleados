/**
 * Clase abstracta que representa a un empleado de la empresa.
 * Contiene los datos comunes y obliga a las subclases a definir
 * su propia forma de calcular el sueldo.
 */
public abstract class Empleado {

    private String codigo;
    private String nombre;
    private String cedula;
    private double sueldoBase;

    public Empleado(String codigo, String nombre, String cedula, double sueldoBase) {
        setCodigo(codigo);
        setNombre(nombre);
        setCedula(cedula);
        setSueldoBase(sueldoBase);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        if (cedula == null || !cedula.trim().matches("\\d{10}")) {
            throw new IllegalArgumentException("La cédula debe tener exactamente 10 dígitos numéricos.");
        }
        this.cedula = cedula.trim();
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        if (sueldoBase <= 0) {
            throw new IllegalArgumentException("El sueldo base debe ser mayor a cero.");
        }
        this.sueldoBase = sueldoBase;
    }

    /** Cada tipo de empleado calcula su remuneración de forma distinta. */
    public abstract double calcularSueldo();

    @Override
    public String toString() {
        return String.format("Código: %s | Nombre: %s | Cédula: %s | Sueldo base: $%.2f",
                codigo, nombre, cedula, sueldoBase);
    }
}
