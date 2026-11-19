package a12_20_uniqueVowels;

import java.util.Scanner;

public class UniqueVowels {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = scanner.nextLine();

        String vowelsList = "AÀÁÄÂEÈÉËÊIÌÍÎÏOÒÓÖÔUÙÚÜÛ";
        String vowelsFound = "";

        // Recorrem cada caràcter del text
        for (int i = 0; i < text.length(); i++) {
            char actual = text.charAt(i);
            char actualUpper = Character.toUpperCase(actual);
            boolean esVocal = false;

            // Comprovem si aquest caràcter és alguna vocal de la llista
            for (int j = 0; j < vowelsList.length(); j++) {
                if (actualUpper == vowelsList.charAt(j)) {
                    esVocal = true;
                    break;
                }
            }

            if (esVocal) {
                boolean jaExisteix = false;
                // Mirem si ja tenim AQUESTA MATEIXA vocal (accent inclòs) a vowelsFound
                for (int o = 0; o < vowelsFound.length(); o++) {
                    if (vowelsFound.charAt(o) == actualUpper) {
                        jaExisteix = true;
                        break;
                    }
                }

                if (!jaExisteix) {
                    vowelsFound = vowelsFound + actualUpper;
                }
            }
        }

        if (!text.isEmpty()) {
            System.out.println("Unique vowels found: " + vowelsFound);
        } else {
            System.out.println("Text not entered");
        }
    }
}