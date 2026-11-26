package org.saddam;

import java.util.Arrays;
import java.util.List;

public class EvenOddNumbers {
    static void main() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> evenNumbers = numbers.stream().filter(n -> n % 2 == 0).toList();
        List<Integer> oddNumbers = numbers.stream().filter(n -> n % 2 != 0).toList();

        System.out.println("Even Number: " +evenNumbers);
        System.out.println("Odd Number: " +oddNumbers);
    }
}
