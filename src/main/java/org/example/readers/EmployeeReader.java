package org.example.readers;

import org.example.models.Employee;

import java.util.Scanner;

public class EmployeeReader {
    private final Scanner scanner;

    public EmployeeReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public Employee read() {
        System.out.println("Introduce los datos del empleado");

        System.out.println("NIF: ");
        String nif = scanner.nextLine();

        System.out.println("Nombre: ");
        String name = scanner.nextLine();

        System.out.println("Apellido: ");
        String apellido = scanner.nextLine();

        System.out.println("Puesto: ");
        String role = scanner.nextLine();

        return new Employee(nif, name, apellido, role);
    }
}
