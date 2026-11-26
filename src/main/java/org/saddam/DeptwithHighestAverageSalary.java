package org.saddam;

import java.util.*;
import java.util.stream.Collectors;

public class DeptwithHighestAverageSalary {
    static void main() {
        List<Employee> employees = List.of(
                new Employee("Alice", "HR", 50000),
                new Employee("Bob", "IT", 80000),
                new Employee("Charlie", "IT", 90000),
                new Employee("David", "Finance", 75000),
                new Employee("Eva", "Finance", 85000),
                new Employee("Frank", "HR", 60000)
        );

        var result = Collections.max(
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
                        .entrySet(),
                Map.Entry.comparingByValue()
        );

        System.out.println("Department: " + result.getKey() + ", Average Salary: " + result.getValue());
    }
}

class Employee {
    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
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