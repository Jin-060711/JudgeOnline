package a12_09_longestText;

import java.util.Scanner;

public class LongestText {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a text (END to finish): ");
        String text = sc.nextLine();
        
        String textLlarg = "";
        int veces = 0;

        while (!text.equalsIgnoreCase("end")) {
            if (text.length() > textLlarg.length()) {
                textLlarg = text;
            }
            veces++;
            
            System.out.println("Enter a text (END to finish): ");
            text = sc.nextLine();
        }

        if (veces == 0) {
            System.out.println("Text not entered");
        } else {
            System.out.println("Longest text length: " + textLlarg.length());
            System.out.println("Text: " + textLlarg);
        }
    }
}
