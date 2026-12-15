package dev.learning;
import java.util.*;

public class SecondProblemDaySix {

    public static int compress(char[] arr) {

        int read = 0;
        int write = 0;

        while (read < arr.length) {

            // Identify the current group
            char currentChar = arr[read];
            int count = 0;

            // Count consecutive occurrences
            while (read < arr.length && arr[read] == currentChar) {
                read++;
                count++;
            }

            // Write the character
            arr[write] = currentChar;
            write++;

            // Write the count only if it is greater than 1
            if (count > 1) {

                // Find the highest place value
                int divisor = 1;

                while (divisor <= count / 10) {
                    divisor *= 10;
                }

                // Write each digit separately
                while (divisor > 0) {

                    int digit = count / divisor % 10;

                    arr[write] = (char) ('0' + digit);
                    write++;

                    divisor /= 10;
                }
            }
        }

        return write;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of characters: ");
        int n = scanner.nextInt();

        char[] arr = new char[n];

        System.out.println("Enter characters:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.next().charAt(0);
        }

        int compressedLength = compress(arr);

        System.out.println(compressedLength);

        for (int i = 0; i < compressedLength; i++) {
            if (i > 0) {
                System.out.print(" ");
            }

            System.out.print(arr[i]);
        }

        System.out.println();

        scanner.close();
    }
}
