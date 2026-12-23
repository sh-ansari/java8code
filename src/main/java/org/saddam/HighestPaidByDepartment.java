package org.saddam;

import java.util.*;
import java.util.stream.Collectors;

public class HighestPaidByDepartment {
    static void main() {

        List<Users> users = Arrays.asList(

                new Users(102, "Saddam", "cse", 400000.00),
                new Users(102, "Sachin", "cse", 650000.00),
                new Users(103, "Sharif", "ece", 60000.00),
                new Users(105, "Abdullah", "civil", 80000.00),
                new Users(105, "Alok", "ece", 90000.00)
        );

        Map<String, Optional<Users>> collect = users.stream()
                .collect(Collectors.groupingBy(Users::getDepartment, Collectors.maxBy(Comparator.comparing(Users::getSalary))));

        System.out.println(collect);
    }


}
