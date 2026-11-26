package org.saddam;

import java.util.HashSet;
import java.util.Set;

public class FirstNonRepeatingChar {
    static void main() {
        String str = "programming";

        Character c1 = str.chars().mapToObj(c -> (char) c)
                .filter(ch -> str.indexOf(ch) == str.lastIndexOf(ch))
                .findFirst().orElse(null);
        System.out.println(c1);
    }
}
