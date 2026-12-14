package dev.learning;

import java.util.ArrayDeque;
import java.util.Scanner;

public class FirstProblemDayTwo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read the number of debris pieces
        System.out.println("==================================");
        System.out.println("      SPACE DEBRIS COLLISION");
        System.out.println("==================================");

        System.out.print("Enter the number of debris pieces: ");
        int n = sc.nextInt();

        // Create a stack using ArrayDeque
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        // Read and process debris pieces
        System.out.println("Enter " + n + " debris pieces (space-separated): ");

        for (int i = 0; i < n; i++) {

            int current = sc.nextInt();

            boolean destroyed = false;

            // Check whether a collision is possible
            while (current < 0
                    && !stack.isEmpty()
                    && stack.peekLast() > 0) {

                int top = stack.peekLast();

                if (top < -current) {

                    // Previous debris is smaller and gets destroyed
                    stack.removeLast();

                } else if (top == -current) {

                    // Both debris pieces have equal size and are destroyed
                    stack.removeLast();
                    destroyed = true;
                    break;

                } else {

                    // Current debris is smaller and gets destroyed
                    destroyed = true;
                    break;
                }
            }

            // Push current debris if it survives
            if (!destroyed) {
                stack.addLast(current);
            }
        }

        // Display the final result
        System.out.println("\n========== FINAL RESULT ==========");

        if (stack.isEmpty()) {

            System.out.println("All destroyed");

        } else {

            System.out.print("Remaining debris: ");

            for (int debris : stack) {
                System.out.print(debris + " ");
            }

            System.out.println();
        }

        System.out.println("==================================");

        sc.close();
    }
}
