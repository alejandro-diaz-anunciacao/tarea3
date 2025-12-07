package org.example.models;

import java.util.Objects;

public class Department {
    private String name;
    private double balance;
    private Employee[] employees;

    public Department(String name, double balance, Employee[] employee) {
        this.name = name;
        this.balance = balance;
        this.employees = employee;
    }

    public void showInfo() {
        System.out.println("Departamento " + name + ". Presupuesto: " + balance);
        for (int i = 0; i < employees.length; i++) {
            System.out.println("Departamento " + (i + 1) + ": ");
            employees[i].showInfo();
        }
    }

    public void showEmployees() {
        for (var employee: employees) {
            employee.showInfo();
            System.out.println();
        }
    }

    public Employee findEmployee(String nif) {
        for (var employee: employees) {
            if (employee.getNif().equals(nif)) {
                return employee;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Double.compare(balance, that.balance) == 0 && Objects.equals(name, that.name) && Objects.equals(employees, that.employees);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, balance, employees);
    }

    @Override
    public String toString() {
        return "Department{" +
                "name='" + name + '\'' +
                ", balance=" + balance +
                ", employee=" + employees +
                '}';
    }
}
