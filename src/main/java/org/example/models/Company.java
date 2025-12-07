package org.example.models;

import java.util.Objects;

public class Company {
    private String name;
    private String cif;
    private Department[] departments;

    public Company(String name, String cif, Department[] department) {
        this.name = name;
        this.cif = cif;
        this.departments = department;
    }

    public void showInfo() {
        System.out.println("Empresa " + name + ". CIF" + cif);
        for (int i = 0; i < departments.length; i++) {
            System.out.println("Departamento " + (i + 1) + ": ");
            departments[i].showInfo();
        }
    }

    public void showDepartment(String departmentName) {
        for (var departments: departments) {
            if (departments.getName().equals(name)) {
                departments.showInfo();
            } else {
                System.out.println("No se encuentra el departamento");
            }
        }
    }

    public Department findDepartment(String departmentName) {
        for (var department: departments) {
            if (department.getName().equals(departmentName)){
                return department;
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

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public Department[] getDepartments() {
        return departments;
    }

    public void setDepartments(Department[] departments) {
        this.departments = departments;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Company company = (Company) o;
        return Objects.equals(name, company.name) && Objects.equals(cif, company.cif) && Objects.equals(departments, company.departments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, cif, departments);
    }

    @Override
    public String toString() {
        return "Company{" +
                "name='" + name + '\'' +
                ", cif='" + cif + '\'' +
                ", department=" + departments +
                '}';
    }
}
