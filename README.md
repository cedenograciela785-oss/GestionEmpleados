# Sistema de gestión de empleados

Aplicación de consola en Java que administra empleados administrativos y empleados por comisión, aplicando Programación Orientada a Objetos.

## Características
- Clase abstracta `Empleado` con constructor, getters, setters y método abstracto `calcularSueldo()`.
- Herencia: `EmpleadoAdministrativo` (sueldo base + $100) y `EmpleadoComision` (sueldo base + 5 % de ventas).
- Polimorfismo mediante una colección de empleados en `GestorEmpleados`.
- Manejo de excepciones con try-catch para datos inválidos.
- Menú interactivo en `Main`.

## Cómo ejecutarlo
Con JDK 17 o superior:

```
javac *.java
java Main
```

También puede abrirse en NetBeans y ejecutar `Main.java`.

## Autor
Tecnológico Universitario Rumiñahui, asignatura de Programación Orientada a Objetos.
