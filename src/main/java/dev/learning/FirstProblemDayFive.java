package dev.learning;
import java.util.*;

public class FirstProblemDayFive {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        ArrayList<Integer> evenNumbers = new ArrayList<>();
        ArrayList<Integer> oddNumbers = new ArrayList<>();

        int evenSum = 0;
        int oddSum = 0;

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {

            int number = scanner.nextInt();

            if (number % 2 == 0) {

                evenNumbers.add(number);
                evenSum += number;

            } else {

                oddNumbers.add(number);
                oddSum += number;
            }
        }

        // Print even numbers.
        System.out.print("Even: ");

        if (evenNumbers.isEmpty()) {
            System.out.println("None");
        } else {
            for (int number : evenNumbers) {
                System.out.print(number + " ");
            }
            System.out.println();
        }

        // Print odd numbers.
        System.out.print("Odd: ");

        if (oddNumbers.isEmpty()) {
            System.out.println("None");
        } else {
            for (int number : oddNumbers) {
                System.out.print(number + " ");
            }
            System.out.println();
        }

        System.out.println("Even Sum: " + evenSum);
        System.out.println("Odd Sum: " + oddSum);

        scanner.close();
    }
}
