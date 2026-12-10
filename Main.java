import java.util.Scanner;

/**
 * Punto de entrada del sistema de gestión de empleados.
 * El método main solo crea los objetos y lanza el menú.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final GestorEmpleados gestor = new GestorEmpleados();

    public static void main(String[] args) {
        int opcion = 0;
        do {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Ingrese un número del 1 al 5.");
                opcion = 0;
                continue;
            }
            ejecutarOpcion(opcion);
        } while (opcion != 5);
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== SISTEMA DE GESTIÓN DE EMPLEADOS =====");
        System.out.println("1. Registrar empleado administrativo");
        System.out.println("2. Registrar empleado por comisión");
        System.out.println("3. Mostrar todos los empleados registrados");
        System.out.println("4. Calcular y mostrar la nómina total");
        System.out.println("5. Salir del sistema");
        System.out.print("Seleccione una opción: ");
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                registrarAdministrativo();
                break;
            case 2:
                registrarComision();
                break;
            case 3:
                mostrarEmpleados();
                break;
            case 4:
                mostrarNomina();
                break;
            case 5:
                System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                break;
            default:
                System.out.println("Opción fuera de rango. Elija un número del 1 al 5.");
        }
    }

    private static void registrarAdministrativo() {
        try {
            System.out.println("\n--- Registro de empleado administrativo ---");
            String codigo = leerTexto("Código: ");
            String nombre = leerTexto("Nombre: ");
            String cedula = leerTexto("Cédula (10 dígitos): ");
            double sueldo = leerDouble("Sueldo base: ");
            gestor.agregar(new EmpleadoAdministrativo(codigo, nombre, cedula, sueldo));
            System.out.println("Empleado administrativo registrado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + " No se registró el empleado.");
        }
    }

    private static void registrarComision() {
        try {
            System.out.println("\n--- Registro de empleado por comisión ---");
            String codigo = leerTexto("Código: ");
            String nombre = leerTexto("Nombre: ");
            String cedula = leerTexto("Cédula (10 dígitos): ");
            double sueldo = leerDouble("Sueldo base: ");
            double ventas = leerDouble("Ventas mensuales: ");
            gestor.agregar(new EmpleadoComision(codigo, nombre, cedula, sueldo, ventas));
            System.out.println("Empleado por comisión registrado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + " No se registró el empleado.");
        }
    }

    private static void mostrarEmpleados() {
        System.out.println("\n--- Empleados registrados ---");
        if (gestor.estaVacio()) {
            System.out.println("Todavía no hay empleados registrados.");
        } else {
            gestor.mostrarTodos();
        }
    }

    private static void mostrarNomina() {
        System.out.println("\n--- Nómina total ---");
        if (gestor.estaVacio()) {
            System.out.println("No hay empleados registrados, la nómina es $0.00.");
        } else {
            System.out.printf("Empleados: %d | Nómina total: $%.2f%n",
                    gestor.cantidad(), gestor.calcularNominaTotal());
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    /**
     * Lee un número decimal. Si el usuario escribe letras o un formato
     * incorrecto, se captura el error y se vuelve a pedir el dato.
     */
    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Dato numérico inválido. Intente nuevamente.");
            }
        }
    }
}
