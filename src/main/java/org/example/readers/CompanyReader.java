package org.example.readers;

import org.example.models.Company;
import org.example.models.Department;

import java.util.Scanner;

public class CompanyReader {
    private final Scanner scanner;
    private final DepartmentReader departmentReader;

    public CompanyReader(Scanner scanner, DepartmentReader departmentReader) {
        this.scanner = scanner;
        this.departmentReader = departmentReader;
    }

    public Company read() {
        System.out.println("Introduce los datos de la empresa");

        System.out.println("Nombre: ");
        String name = scanner.nextLine();

        System.out.println("CIF: ");
        String cif = scanner.nextLine();

        System.out.println("¿Cuántos departamentos tiene la empresa?");
        int numDepartments = scanner.nextInt();
        scanner.nextLine();

        Department[] departments = new Department[numDepartments];

        for (int i = 0; i < numDepartments; i++) {
            departments[i] = departmentReader.read();
        }

        return new Company(name, cif, departments);
    }
}
