package a12_03_splitLettersDigits;

import java.util.Scanner;

public class SplitLettersDigits {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = entrada.nextLine();

        if (text.isEmpty()) {
            System.out.println("Text not entered");
        } else {
            String letters = "";
            String digits = "";

            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);

                if (Character.isLetter(ch)) {
                    letters = letters + ch;
                } else if (Character.isDigit(ch)) {
                    digits = digits + ch;
                }
            }

            System.out.println("Letters: " + letters);
            System.out.println("Digits: " + digits);
        }
    }
}