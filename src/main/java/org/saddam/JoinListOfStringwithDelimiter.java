package org.saddam;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinListOfStringwithDelimiter {
    static void main() {
        List<String> names = Arrays.asList(
                "Java", "Spring", "Microservices"
        );

        String joinedNames = names.stream()
                .collect(Collectors.joining(", "));

        System.out.println("Joined String: " + joinedNames);
    }
}
