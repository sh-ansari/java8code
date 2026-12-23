package org.saddam;

import java.util.*;
import java.util.stream.Collectors;

public class DeptwithHighestAverageSalary {
    static void main() {
        List<EMp> employees = List.of(
                new EMp("Alice", "HR", 50000),
                new EMp("Bob", "IT", 80000),
                new EMp("Charlie", "IT", 90000),
                new EMp("David", "Finance", 75000),
                new EMp("Eva", "Finance", 85000),
                new EMp("Frank", "HR", 60000)
        );

        var result = Collections.max(
                employees.stream()
                        .collect(Collectors.groupingBy(EMp::getDepartment, Collectors.averagingDouble(EMp::getSalary)))
                        .entrySet(),
                Map.Entry.comparingByValue()
        );

        System.out.println("Department: " + result.getKey() + ", Average Salary: " + result.getValue());
    }
}

class EMp {
    private String name;
    private String department;
    private double salary;

    public EMp(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}