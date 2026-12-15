package dev.learning;

import java.util.*;

public class FirstProblemDayFour {

    public static void findLargestGroup(int[] scores, int n, int d) {

        int left = 0;

        int maxSize = 0;
        int bestLeft = 0;
        int bestRight = 0;

        for (int right = 0; right < n; right++) {

            // Shrink the window while it is invalid.
            while (scores[right] - scores[left] > d) {
                left++;
            }

            // Calculate the current valid window size.
            int currentSize = right - left + 1;

            // Update only if we found a strictly larger group.
            if (currentSize > maxSize) {
                maxSize = currentSize;
                bestLeft = left;
                bestRight = right;
            }
        }

        // Print the largest group size.
        System.out.println(maxSize);

        // Print the scores in the selected group.
        for (int i = bestLeft; i <= bestRight; i++) {
            if (i > bestLeft) {
                System.out.print(" ");
            }

            System.out.print(scores[i]);
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int d = scanner.nextInt();

        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            scores[i] = scanner.nextInt();
        }

        findLargestGroup(scores, n, d);

        scanner.close();
    }
}
