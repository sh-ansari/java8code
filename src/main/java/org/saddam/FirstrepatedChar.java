package org.saddam;

import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstrepatedChar {
    static void main() {
        String str = "programming";

        Character c1 = str.chars().mapToObj(c -> (char) c)
//                .filter(c-> str.indexOf(c) != str.lastIndexOf(c)).findFirst().ifPresent(System.out::println);


                .collect(Collectors.groupingBy(
                        Function.identity(), LinkedHashMap::new, Collectors.counting()
                ))
                .entrySet().stream().filter(e -> e.getValue() > 1)
                .map(c -> c.getKey())
                .findFirst()
                .orElse(null);

        System.out.println("First Repated Char: " +c1);
    }

}
