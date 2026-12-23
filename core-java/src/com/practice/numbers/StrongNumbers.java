package com.practice.numbers;

import java.util.Scanner;

/**
 * A strong number (also called a strong factorial number)
 * is a positive integer where the sum of the factorials of
 * its individual digits equals the number itself.
 * Example: 145 is a strong number because 1! + 4! + 5! = 1 + 24 + 120 = 145.
 * 1 is also considered a strong number because 1! = 1.
 * 2 is also considered a strong number because 2! = 2.
 */

public class StrongNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = scanner.nextInt();
        int originalNumber = number;
        int sum = 0;
        int temp = number;
        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }
        if (sum == originalNumber) {
            System.out.println(originalNumber + " is a Strong Number.");
        } else {
            System.out.println(originalNumber + " is not a Strong Number.");
        }
    }

    private static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}
