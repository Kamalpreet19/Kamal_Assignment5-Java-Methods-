/*Extend or Create a NumberChecker utility class and perform following task.
 Call from main() method the different methods and display results. Make sure all
  are static methods
 */

import java.util.Scanner;

public class DigitChecker {
    public static int countDigits(int number) {
        return String.valueOf(number).length();
    }

    public static int[] getDigits(int number) {
        String numStr = String.valueOf(number);
        int[] digits = new int[numStr.length()];
        for (int i = 0; i < numStr.length(); i++) {
            digits[i] = numStr.charAt(i) - '0';
        }
        return digits;
    }

    public static int[] reverseArray(int[] digits) {
        int n = digits.length;
        int[] reversed = new int[n];
        for (int i = 0; i < n; i++) {
            reversed[i] = digits[n - 1 - i];
        }
        return reversed;
    }

    public static boolean areArraysEqual(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) return false;
        }
        return true;
    }

    public static boolean isPalindrome(int number) {
        int[] digits = getDigits(number);
        int[] reversed = reverseArray(digits);
        return areArraysEqual(digits, reversed);
    }

    public static boolean isDuckNumber(int[] digits) {
       
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == 0) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int[] digits = getDigits(number);

        System.out.println("Count of digits: " + countDigits(number));

        int[] reversed = reverseArray(digits);
        System.out.print("Reversed digits: ");
        for (int d : reversed) {
            System.out.print(d);
        }
        System.out.println();

        System.out.println("Digits equal to reversed? " + areArraysEqual(digits, reversed));

        System.out.println("Palindrome number? " + isPalindrome(number));

        System.out.println("Duck Number? " + isDuckNumber(digits));

    }
    
}
