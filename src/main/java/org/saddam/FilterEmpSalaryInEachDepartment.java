package org.saddam;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilterEmpSalaryInEachDepartment {

    public static void main(String[] args) {

        List<Emp> empList1 = Arrays.asList(
                new Emp(1, "A", "IT", 60000),
                new Emp(2, "B", "IT", 40000),
                new Emp(3, "C", "HR", 70000),
                new Emp(4, "D", "HR", 30000),
                new Emp(5, "E", "Finance", 80000),
                new Emp(6, "F", "Finance", 45000)
        );

        Map<String, List<Emp>> result = empList1.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.groupingBy(Emp::getDepartment));

        result.forEach((department, empList) -> {
            System.out.println(department);
            empList.forEach(e ->
                    System.out.println(e.getName() + " " + e.getSalary())
            );
        });
    }
}

 class Emp{
     int id;
     String name;
     String department;
     double salary;

     Emp(int id, String name, String department, double salary) {
         this.id = id;
         this.name = name;
         this.department = department;
         this.salary = salary;
     }

     public String getName() {
         return name;
     }

     public String getDepartment() {
         return department;
     }

     public double getSalary() {
         return salary;
     }
 }