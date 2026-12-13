package dev.learning;

import java.util.Scanner;

public class FirstProblemDayOne {

    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length of the array : ");
        int n = sc.nextInt();

        System.out.println("Enter the array elements : ");

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target : ");
        int target = sc.nextInt();

        int left = 0;
        int right = n - 1;
        boolean found = false;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                found = true;
                System.out.println("Pair found :D : " + arr[left] + " , " + arr[right]);
                break;
            } else if (sum < target)
                left++;
            else
                right--;

        }

        if (!found)
            System.out.println("No pair found :( ");

        sc.close();
    }
}