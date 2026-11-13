package a12_05_reverseString;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a text: ");
        String text = sc.nextLine();
        
        if (text.isEmpty()) {
            System.out.println("Text not entered");
        } else {
            String reves = "";
            for (int i = text.length() - 1; i >= 0; i--) {
                char ch = text.charAt(i);
                reves = reves + ch;
            }
            System.out.println(reves);
        }
        
    }
}
