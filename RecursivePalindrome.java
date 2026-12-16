import java.util.Scanner;

public class RecursivePalindrome {

    private static int reverseHelper(int remaining, int reversedSoFar) {
        if (remaining == 0) {
            return reversedSoFar;
        }
        int lastDigit = remaining % 10;
        return reverseHelper(remaining / 10, reversedSoFar * 10 + lastDigit);
    }

    public static boolean isPalindrome(int number) {
        if (number < 0) {
            return false;
        }
        return number == reverseHelper(number, 0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        if (isPalindrome(num)) {
            System.out.println(num + " is a palindrome number.");
        } else {
            System.out.println(num + " is not a palindrome number.");
        }

        scanner.close();
    }
}
