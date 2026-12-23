package org.saddam;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByDepartment {
    static void main() {

        List<Users> users = Arrays.asList(

                new Users(102, "Saddam", "Cse", 400000.00),
                new Users(102, "Sachin", "ee", 650000.00),
                new Users(103, "Sharif", "ece", 60000.00),
                new Users(105, "Abdullah", "civil", 80000.00),
                new Users(105, "Alok", "eee", 90000.00)
        );

        Map<String, Double> collect = users.stream()
                .collect(Collectors.groupingBy(Users::getDepartment, Collectors.averagingDouble(Users::getSalary)));
        System.out.println(collect);
    }

}
