package a12_06_firstAndLastLetter;

import java.util.Scanner;

public class FirstAndLastLetter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter word:");
        String text = sc.nextLine();
        
        int cont = 0;
        boolean primeraVolta = true;
        String textLletra = "";

        while (!text.equalsIgnoreCase("end")) {
            if (text.length() >= 2) {
                char primer = text.charAt(0);
                char ultim = text.charAt(text.length() - 1);

                if (Character.isLetter(primer) && Character.isLetter(ultim) && Character.toLowerCase(primer) == Character.toLowerCase(ultim)) {

                    if (primeraVolta) {
                        textLletra = text;
                        primeraVolta = false;
                    } else {
                        textLletra = textLletra + "\n" + text;
                    }
                    cont++;
                }
            }

            System.out.println("Enter word:");
            text = sc.nextLine();
        }

        if (cont == 0) {
            System.out.println("No words entered");
        } else {
            System.out.println("Total words: " + cont);
            System.out.println(textLletra);
        }
    }
}
