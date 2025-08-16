package org.example.lambdafunction;

import lombok.Getter;

import java.util.List;

public class Project {
    private String projectName;
    @Getter
    private List<Employee> employees;

    public Project(String projectName, List<Employee> employees) {
        this.projectName = projectName;
        this.employees = employees;
    }
}