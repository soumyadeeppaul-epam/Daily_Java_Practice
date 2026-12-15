package dev.learning;
import java.util.*;

public class SecondProblemDayFour {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of days (N): ");
        int n = scanner.nextInt();

        System.out.print("Enter number of queries (Q): ");
        int q = scanner.nextInt();

        long[] prefix = new long[n + 1];

        System.out.println("Enter daily steps:");

        // Build the prefix sum array.
        for (int i = 1; i <= n; i++) {

            System.out.print("Day " + i + ": ");

            long steps = scanner.nextLong();

            prefix[i] = prefix[i - 1] + steps;
        }

        System.out.println("\nEnter your queries:");

        // Answer each query in O(1).
        for (int i = 1; i <= q; i++) {

            System.out.print("Query " + i + " (L R): ");

            int left = scanner.nextInt();
            int right = scanner.nextInt();

            long totalSteps = prefix[right] - prefix[left - 1];

            System.out.println("Total steps: " + totalSteps);
        }

        scanner.close();
    }
}
