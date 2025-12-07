package org.example.readers;

import org.example.models.Department;
import org.example.models.Employee;

import java.util.Scanner;

public class DepartmentReader {
    private final Scanner scanner;
    private final EmployeeReader employeeReader;

    public DepartmentReader(Scanner scanner, EmployeeReader employeeReader) {
        this.scanner = scanner;
        this.employeeReader = employeeReader;
    }



    public Department read() {
        System.out.println("Introduce los datos del departamento");

        System.out.println("Nombre: ");
        String name = scanner.nextLine();

        System.out.println("Presupuesto: ");
        Double balance = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("¿Cuántos empleados tiene el departamento?");
        int numEmployees = scanner.nextInt();
        scanner.nextLine();

        Employee[] employees = new Employee[numEmployees];
        for (int i = 0; i < numEmployees; i++) {
            employees[i] = employeeReader.read();
        }

        return new Department(name, balance, employees);
    }
}
