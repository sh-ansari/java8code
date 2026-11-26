package org.saddam;

import java.util.Arrays;
import java.util.List;

public class ListOfStringToUpperCase {
    static void main() {
        List<String> names = Arrays.asList("java", "spring", "hibernate");

        names.stream().map(String::toUpperCase).forEach(System.out::println);
    }
}
