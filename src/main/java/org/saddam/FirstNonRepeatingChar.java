package org.saddam;

import java.util.*;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
    static void main() {
        String str = "programming";

        Character c1 = str.chars().mapToObj(c -> (char) c)
                .filter(ch -> str.indexOf(ch) == str.lastIndexOf(ch))
                .findFirst().orElse(null);
        System.out.println(c1);

        Optional<Map.Entry<Character, Long>> first = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1).findFirst();
        System.out.println(first);
    }
}
