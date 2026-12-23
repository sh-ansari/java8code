package org.saddam;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOfEachElementOccurance {
    static void main() {
        List<String> list = Arrays.asList("Allahabad", "Bombay", "Chennai", "Delhi", "Bombay", "Farukhabad", "Delhi");

        Map<String, Long> collect = list.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(collect);

    }
}
