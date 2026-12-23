package org.saddam;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLength {
    static void main() {
        List<String> list = Arrays.asList("Allahabad", "Bombay", "Chennai", "Delhi", "Eastern", "Farukhabad", "Ganagnagar");

        Map<Integer, List<String>> collect = list.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(collect);
    }
}
