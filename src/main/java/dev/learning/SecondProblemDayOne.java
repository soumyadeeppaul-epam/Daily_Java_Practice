package dev.learning;

import java.util.Scanner;

public class SecondProblemDayOne {

    public static String reverse(String str)
    {
        char[] chars = str.toCharArray();

        reverse(chars,0,chars.length - 1);

        return new String(chars);
    }

    private static void reverse(char[] chars, int left, int right)
    {
        if (left >= right) {
            return;
        }

        char temp = chars[left];
        chars[left] = chars[right];
        chars[right] = temp;

        reverse(chars, left + 1, right - 1);
    }

    public static boolean isPalindrome(String str, int left, int right) {

        if (left >= right) {
            return true;
        }

        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }

        return isPalindrome(str, left + 1, right - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        System.out.println("Reversed: " + reverse(input));

        boolean result = isPalindrome(input, 0, input.length() - 1);

        System.out.println("Palindrome: " + (result ? "Yes" : "No"));

        sc.close();
    }
}
