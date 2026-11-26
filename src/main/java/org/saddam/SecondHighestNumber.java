package org.saddam;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondHighestNumber {
    static void main() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 2, 5,4,4, 3,7, 6);

        Integer i = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1)
                .findFirst().orElse(null);
        System.out.println(i);
    }
}
