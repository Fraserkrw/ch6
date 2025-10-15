import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("This program is meant to check for palindromes.");
        System.out.println("Please enter a word or sentence:");
        String input = in.nextLine();
        if (isPalindrome(input)) {
            System.out.println("This is a palindrome."); 
        } else {
            System.out.println("This is not a palindrome.");
        }
    }

    public static boolean isPalindrome(String str) {
        String backwards = "";
        String forwards = "";
        String nonLetters = ",.:;()[]{}!?@#$%^&* ";
        for (int i = str.length(); i > 0; i--) {
            if (nonLetters.contains(str.substring(i-1, i)) == false) {
                backwards = backwards + str.substring(i-1, i);
            }
        }
        for (int i = 0; i < str.length(); i++) {
            if (nonLetters.contains(str.substring(i, i+1)) == false) {
                forwards = forwards + str.substring(i, i+1);
            }
        }
        backwards = backwards.toLowerCase();
        forwards = forwards.toLowerCase();
        if (backwards.equals(forwards)) {
            return true;
        } else {
            return false;
        }
    }
}