package com.practice.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 1, 2);

        List<Integer> result = numbers.stream()
                .filter(num -> Collections.frequency(numbers, num) == 1)
                .collect(Collectors.toList());

        System.out.println("Original List: " + numbers);
        System.out.println("Result: " + result);
    }
}
