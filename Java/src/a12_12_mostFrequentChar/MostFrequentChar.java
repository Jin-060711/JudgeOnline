package a12_12_mostFrequentChar;

import java.util.Scanner;

public class MostFrequentChar {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = scanner.nextLine();

        char maxChar = ' ';
        int maxCount = 0;
        String wordTime;

        for (int i = 0; i < text.length(); i++) {

            char currentChar = text.charAt(i);

            if (currentChar != ' ') {

                int count = 0;

                for (int j = 0; j < text.length(); j++) {

                    if (text.charAt(j) == currentChar) {
                        count++;
                    }
                }

                if (count > maxCount) {
                    maxCount = count;
                    maxChar = currentChar;
                }
            }
        }

        if (maxCount == 1) {
            wordTime = "time";
        } else {
            wordTime = "times";
        }

        System.out.println("Most frequent character: '" + maxChar  + "' appears " + maxCount + " " + wordTime);
    }
}