package org.example.lambdafunction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class companyReport {
    private static List<Project> projects;
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Pratham", "Management", 800000);
        Employee e2 = new Employee(2, "Nidip", "SWE", 750000);
        Employee e3 = new Employee(3, "Jaiveer", "SWE", 600000);
        Employee e4 = new Employee(4, "Radib", "Management", 1500000);
        Employee e5 = new Employee(5, "Samprat", "SWE", 400000);

        Project p1 = new Project("PA", Arrays.asList(e1, e2, e3));
        Project p2 = new Project("PB", Arrays.asList(e3, e4, e5));
        Project p3 = new Project("PC", Arrays.asList(e2, e5));
        projects = new ArrayList<>(Arrays.asList(p1, p2, p3));

        System.out.println("List of employees in SWE dept earning more than $5,00,000: " + getEmployeesNameCriteria1("SWE", 500000));
        System.out.println("List of all employees earning more than $7,00,000: " + getEmployeeNameCriteria2(700000));
    }
    public static List<String> getEmployeesNameCriteria1(String department, double thresholdSalary){
        return projects.stream()
                .flatMap(p -> p.getEmployees().stream())
                .distinct()
                .filter(e -> department.equals(e.getDepartment()) && e.getSalary() > thresholdSalary)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
    public static List<String> getEmployeeNameCriteria2(double thresholdSalary){
        return projects.stream()
                .flatMap(p -> p.getEmployees().stream())
                .filter(e -> e.getSalary() > thresholdSalary)
                .map(Employee::getName)
                .distinct()
                .collect(Collectors.toList());
    }
}
