package org.saddam;

import java.util.Arrays;
import java.util.List;

public class SortListOfString {
    static void main() {
        List<String> names = Arrays.asList(
                "Rahul", "Amit", "John", "David"
        );
        names.stream().sorted().forEach(System.out::println);
    }
}
