package org.saddam;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionNumberIntoEvenOdd {
    static void main() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        Map<Boolean, List<Integer>> collect = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(collect);
        System.out.println("Odd numbers (false): " + collect.get(false));
        System.out.println("Even numbers (true): " + collect.get(true));
    }
}
