package org.saddam;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicate {
    static void main() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4,6,7,6, 2, 5, 3, 6);

        Set<Integer> seen = new HashSet<>();

        List<Integer> duplicate = numbers.stream().filter(n -> !seen.add(n)).toList();
        System.out.println(duplicate);


    }
}
