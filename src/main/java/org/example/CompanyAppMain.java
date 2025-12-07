package org.example;

import org.example.app.CompanyApp;
import org.example.readers.CompanyReader;
import org.example.readers.DepartmentReader;
import org.example.readers.EmployeeReader;

import java.util.Scanner;

public class CompanyAppMain {
    static void main() {
        var scanner = new Scanner(System.in);
        var employeeReader = new EmployeeReader(scanner);
        var departmentReader = new DepartmentReader(scanner, employeeReader);
        var companyReader = new CompanyReader(scanner, departmentReader);
        var companyApp = new CompanyApp(scanner, companyReader);

        companyApp.run();
    }
}
