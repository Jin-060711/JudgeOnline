package a12_15_textWithMaxVowels;

import java.util.Scanner;

public class TextWithMaxVowels {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		String vowels = "AÀÁÄÂEÈÉËÊIÍÌÏÎOÒÓÖÔUÙÚÜÛ";

		System.out.println("Enter text (enter to finish):");
		String text = scanner.nextLine();

		String textLlarg = "";
		int maxVowels = -1;

		while (!text.isBlank()) {
			int count = 0;

			for (int i = 0; i < text.length(); i++) {
				char currentChar = Character.toUpperCase(text.charAt(i));
				boolean found = false;

				for (int j = 0; j < vowels.length() && !found; j++) {
					if (currentChar == vowels.charAt(j)) {
						count++;
						found = true;
					}
				}
			}

			if (count > maxVowels) {
				maxVowels = count;
				textLlarg = text;
			} else if (count == maxVowels) {
				textLlarg += ", " + text;
			}

			System.out.println("Enter text (enter to finish):");
			text = scanner.nextLine();
		}

		if (maxVowels == -1) {
			System.out.println("Text not entered");
		} else {
			System.out.println("Quantity of vowels: " + maxVowels);
			System.out.println("Text: " + textLlarg);
		}
	}
}
