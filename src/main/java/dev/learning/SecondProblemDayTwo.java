package dev.learning;

import java.util.Scanner;

public class SecondProblemDayTwo {

    public static int countFlippedBits(int a, int b) {

        // XOR produces 1 wherever the corresponding bits are different.
        int xor = a ^ b;

        int count = 0;

        // Count the number of 1s in the XOR result.
        while (xor > 0) {

            // Check the rightmost bit.
            count += xor & 1;

            // Remove the rightmost bit.
            xor = xor >> 1;
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       CORRUPTED SIGNAL BITS");
        System.out.println("================================");

        System.out.print("Enter the number of test cases: ");
        int t = scanner.nextInt();

        for (int i = 1; i <= t; i++) {

            System.out.println();
            System.out.println("Test Case " + i);

            System.out.print("Enter sent value (A): ");
            int a = scanner.nextInt();

            System.out.print("Enter received value (B): ");
            int b = scanner.nextInt();

            int result = countFlippedBits(a, b);

            System.out.println("Number of flipped bits: " + result);
        }

        scanner.close();
    }
}
