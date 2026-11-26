package org.saddam;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfEachElement {
    static void main() {
        List<Integer> list = Arrays.asList(1, 2, 3, 2, 1, 4, 5, 3);
        Map<Integer, Long> collect = list.stream()
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(collect);

    }
}
