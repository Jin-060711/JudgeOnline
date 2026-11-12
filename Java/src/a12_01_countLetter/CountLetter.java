package a12_01_countLetter;

import java.util.Scanner;

public class CountLetter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = sc.nextLine();

        if (text.isBlank()) {
            System.out.println("Text not entered");
        } else {
            System.out.println("Enter letter:");
            char letra = sc.next().charAt(0);

            int cont = 0;
            for (int i = 0; i < text.length(); i++) {
                if (Character.toLowerCase(text.charAt(i)) == Character.toLowerCase(letra)) {
                    cont++;
                }
            }
            System.out.println("Occurrences: " + cont);
        }
    }
}
