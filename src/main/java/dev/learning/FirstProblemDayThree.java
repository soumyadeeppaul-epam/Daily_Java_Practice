package dev.learning;
import java.util.*;

public class FirstProblemDayThree {

    private static boolean isSafe(long[] prefix , int n , int length,long limit)
    {
        long maxSum = 0;

        for(int start = 0; start + length <= n; start++)
        {
            int end = start + length - 1;
            long windowSum = prefix[end + 1] - prefix[start];
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum <= limit;
    }

    public static int findLongestSafeLength(int[] arr, long[] prefix , int n , long limit)
    {
        int low = 1;
        int high = n;

        int answer = 0;

        while(low <= high)
        {
            int mid = low + (high- low) / 2;
            if(isSafe(prefix,n,mid,limit))
            {
                answer = mid;
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("       POWER GRID SAFETY WINDOW");
        System.out.println("==================================");

        System.out.print("Enter number of hours (N): ");
        int n = scanner.nextInt();

        System.out.print("Enter safety limit (C): ");
        long limit = scanner.nextLong();

        int[] arr = new int[n];

        System.out.println("Enter consumption values:");

        for (int i = 0; i < n; i++) {
            System.out.print("Hour " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        // Step 1: Build Prefix Sum array.
        long[] prefix = new long[n + 1];

        prefix[0] = 0;

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        // Step 2: Find the largest safe length.
        int result = findLongestSafeLength(arr, prefix, n, limit);

        // Step 3: Display the answer.
        System.out.println();
        System.out.println("Largest safe window length: " + result);

        scanner.close();
    }
}
