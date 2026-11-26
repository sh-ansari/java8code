package org.saddam;

import java.util.Arrays;
import java.util.List;

public class MaxMinNumber {
    static void main() {
        List<Integer> numbers = Arrays.asList(10, 5, 30, 2, 50,20);
        Integer max = numbers.stream().max(Integer::compareTo).get();
        Integer min = numbers.stream().min(Integer::compareTo).get();

        System.out.println("max: " + max);
        System.out.println("min: " + min);
    }
}
