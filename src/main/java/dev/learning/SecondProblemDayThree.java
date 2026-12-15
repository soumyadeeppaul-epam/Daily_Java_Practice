package dev.learning;
import java.util.*;

public class SecondProblemDayThree {

    private static void swap(char[] patient , int i , int j)
    {
        char temp = patient[i];
        patient[i] = patient[j];
        patient[j] = temp;
    }

    public static void arrangePatients(char[] patients)
    {
        int low = 0;
        int mid = 0;
        int high = patients.length - 1;

        while(mid <= high)
        {
            if(patients[mid] == 'C')
            {
                swap(patients,low, mid);
                low++;
                mid++;
            }

            else if (patients[mid] == 'S')
            {
                mid++;
            }
            else if (patients[mid] == 'M')
            {
                swap(patients,mid,high);
                high--;

            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        char[] patients = new char[n];

        for (int i = 0; i < n; i++) {
            patients[i] = scanner.next().charAt(0);
        }

        arrangePatients(patients);

        for (int i = 0; i < n; i++) {

            if (i > 0) {
                System.out.print(" ");
            }

            System.out.print(patients[i]);
        }

        System.out.println();

        scanner.close();
    }
}
