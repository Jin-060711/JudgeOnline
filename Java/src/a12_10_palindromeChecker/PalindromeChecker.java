package a12_10_palindromeChecker;

import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter word: ");
        String text = sc.nextLine();

        if (text.isEmpty()) {
            System.out.println("Word not entered");
        } else {
            String textAlreves = "";
            
            for (int i = text.length() - 1; i >= 0; i--) {
                char ch = text.charAt(i);
                textAlreves = textAlreves + ch;
            }

            String ignoraAlreves = textAlreves.toLowerCase();
            String ignoraNormal = text.toLowerCase();

            if (ignoraNormal.equals(ignoraAlreves)) {
                System.out.println("Palindrome: true");
            } else {
                System.out.println("Palindrome: false");
            }
        }
    }
}
