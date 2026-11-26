package org.saddam;

import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfEachChar {
    static void main() {
        String str = "programming";
        Map<Character, Long> collect = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(collect);
    }
}
