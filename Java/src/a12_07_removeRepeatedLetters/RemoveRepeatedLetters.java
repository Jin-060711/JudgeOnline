package a12_07_removeRepeatedLetters;

import java.util.Scanner;

public class RemoveRepeatedLetters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a text: ");
        String text = scanner.nextLine();


        if (text.isEmpty()) {
            System.out.println("Text not entered");
        } else {
            String cleanText = "";
            cleanText += text.charAt(0);

            for (int i = 1; i < text.length(); i++) {
                char actual = text.charAt(i);
                char lastSaved = cleanText.charAt(cleanText.length() - 1);

                if (actual != lastSaved) {
                    cleanText += actual;
                }
            }

            System.out.println("Clean text: " + cleanText);
        }
    }
}