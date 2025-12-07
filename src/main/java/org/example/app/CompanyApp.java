package org.example.app;

import org.example.models.Company;
import org.example.models.Department;
import org.example.models.Employee;
import org.example.readers.CompanyReader;

import java.util.Scanner;

public class CompanyApp {
    private final Scanner scanner;
    private final CompanyReader companyReader;

    public CompanyApp(Scanner scanner, CompanyReader companyReader) {
        this.scanner = scanner;
        this.companyReader = companyReader;
    }

    public void run() {
        Company company = companyReader.read();
        int option;

        do {
            System.out.println("Seleccione una opción");
            System.out.println("1. Mostrar datos de departamento");
            System.out.println("2. Mostrar empleados de un departamento");
            System.out.println("3. Mostrar datos de empleado de un departamento");
            System.out.println("4. Salir");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    runOption1(company);
                    break;

                case 2:
                    runOption2(company);
                    break;
                    
                case 3:
                    runOption3(company);
                    break;

                case 4:
                    System.out.println("Finalizando el programa");
                    break;
            }

        } while (option != 4);
    }

    public String askDepartmentName() {
        System.out.println("Nombre del departamento");
        String departmentName = scanner.nextLine();
        return departmentName;
    }

    public String askNif() {
        System.out.println("NIF del empleado");
        String nif = scanner.nextLine();
        return nif;
    }

    private void runOption1(Company company) {
        String departmentName = askDepartmentName();
        company.showDepartment(departmentName);
    }

    private void runOption2(Company company) {
        String departmentName = askDepartmentName();
        Department department = company.findDepartment(departmentName);
        if (department != null) {
            department.showEmployees();
        } else {
            System.out.println("No se encuentra el departamento");
        }
    }

    private void runOption3(Company company) {
        String departmentName = askDepartmentName();
        Department department = company.findDepartment(departmentName);
        if (department != null) {
            String nif = askNif();
            Employee employee = department.findEmployee(nif);
            if (employee != null) {
                employee.showInfo();
            } else {
                System.out.println("No encuentra el empleado en el departamento");
            }
        } else {
            System.out.println("No existe el departamento");
        }
    }
}
