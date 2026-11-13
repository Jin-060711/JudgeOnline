package a12_11_countVowels;

import java.util.Scanner;

public class CountVowels {

	public static void main(String[] args) {
		
        Scanner scanner = new Scanner(System.in);
		String vowels = "AÀÁÄÂEÈÉËÊIÍÌÏÎOÒÓÖÔUÙÚÜÛ";

        System.out.println("Enter text:");
		String text = scanner.nextLine();
        int cont = 0;

        if(text.isEmpty()){
            System.out.println("Text not entered");
        }else{
            String textUper = text.toUpperCase();

            for (int i  = 0; i < vowels.length(); i++) {
                for (int j = 0; j < textUper.length(); j++) {
                    if(vowels.charAt(i) == textUper.charAt(j)){
                        cont++;
                    }	
                }	
			}
            System.out.println("Quantity of vowels: " + cont);
        }		
			
	}

}