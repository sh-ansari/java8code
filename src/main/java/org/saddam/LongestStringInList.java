package org.saddam;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestStringInList {
    static void main() {
        List<String> names = Arrays.asList(
                "Java", "SpringBoot", "Microservices", "SQL"
        );

        String s = names.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse(null);
        System.out.println(s);
    }
}
