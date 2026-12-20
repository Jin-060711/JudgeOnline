import java.util.Scanner;

public class ArrayString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String[] words = {"Java", "Python", "Java", "Kotlin", "C", "JavaScript",
						  "Python", "Ruby", "c++", "Java", "Swift", "Go", "Kotlin",
						  "JavaScript", "PHP"};
		menu();

		int option = sc.nextInt();
		sc.nextLine();
		String word = "";
		int[] arrayInt = null;
		String[] arrayString = null;

		switch (option) {
			case 1:
				System.out.println("Longest word = " + findLongest(words));
				break;
			case 2:
				System.out.println("Shortest word = " + findShortest(words));
				break;
			case 3:
				System.out.print("Word: ");
				word = sc.nextLine();
				System.out.println("Occurrences = " + countOccurrences(words, word));
				break;
			case 4:
				System.out.print("Word: ");
				word = sc.nextLine();
				System.out.println("First position = " + findFirsPosirion(words, word));
				break;
			case 5:
				System.out.print("Word: ");
				word = sc.nextLine();
				arrayInt = findAllPositions(words, word);
				if (arrayInt.length == 0) {
					System.out.println(-1);
				} else {
					System.out.print("[");
					for (int i = 0; i < arrayInt.length; i++) {
						System.out.print(arrayInt[i]);
						if (i < arrayInt.length - 1) {
							System.out.print(", ");
						}
					}
					System.out.println("]");
				}
				break;
			case 6:
				arrayString = toUpperCase(words);
				System.out.print("[");
				for (int i = 0; i < arrayString.length; i++) {
					System.out.print(arrayString[i]);
					if (i < arrayString.length - 1) {
						System.out.print(", ");
					}
				}
				System.out.println("]");
				break;
			case 7:
				System.out.print("Minimum length: ");
				int minLength = sc.nextInt();
				arrayString = filterByLength(words, minLength);
				System.out.print("[");
				for (int i = 0; i < arrayString.length; i++) {
					System.out.print(arrayString[i]);
					if (i < arrayString.length - 1) {
						System.out.print(", ");
					}
				}
				System.out.println("]");
				break;
			case 8:
				System.out.print("Word to remove: ");
				word = sc.nextLine();
				arrayString = removeString(words, word);
				System.out.print("[");
				for (int i = 0; i < arrayString.length; i++) {
					System.out.print(arrayString[i]);
					if (i < arrayString.length - 1) {
						System.out.print(", ");
					}
				}
				System.out.println("]");
				break;
			case 9:
				System.out.print("Initial letter: ");
				word = sc.nextLine();
				System.out.println("Count = " + countByInitial(words, word));
				break;
			case 10:
				arrayString = reverseStrings(words);
				System.out.print("[");
				for (int i = 0; i < arrayString.length; i++) {
					System.out.print(arrayString[i]);
					if (i < arrayString.length - 1) {
						System.out.print(", ");
					}
				}
				System.out.println("]");
				break;
			default:
				break;
		}
	}

	public static void menu() {
		System.out.println("1.Find yhe longest word");
		System.out.println("2.Fin the shortest word");
		System.out.println("3.Count occurrences of a word:");
		System.out.println("4.Find first position of a word:");
		System.out.println("5.Find all position of a word:");
		System.out.println("6.Convert all words to uppercase:");
		System.out.println("7.Filter words by minimum length:");
		System.out.println("8.Remove a word:");
		System.out.println("9.Count words by initial lletter:");
		System.out.println("10.Reverse all words:");
		System.out.println("0.Quit:");
	}

	public static String findLongest(String[] array) {
		String word = "";
		for (int i = 0; i < array.length; i++) {
			if (array[i].length() > word.length()) {
				word = array[i];
			}
		}
		return word;
	}

	public static String findShortest(String[] array) {
		String shortword = array[0];
		for (int i = 0; i < array.length; i++) {
			if (array[i].length() < shortword.length()) {
				shortword = array[i];
			}
		}
		return shortword;
	}

	public static int countOccurrences(String[] array, String word) {
		int cont = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].equalsIgnoreCase(word)) {
				cont++;
			}
		}
		return cont;
	}

	public static int findFirsPosirion(String[] array, String word) {
		boolean trobat = false;
		int posicio = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].equalsIgnoreCase(word)) {
				trobat = true;
				posicio = i;
				break;
			}
		}
		if (trobat) {
			return posicio;
		} else {
			return -1;
		}
	}

	public static int[] findAllPositions(String[] array, String word) {
		int cont = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].equalsIgnoreCase(word)) {
				cont++;
			}
		}
		int[] allPosition = new int[cont];
		int pos = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].equalsIgnoreCase(word)) {
				allPosition[pos++] = i;
			}
		}
		return allPosition;
	}

	public static String[] toUpperCase(String[] array) {
		String[] upercase = new String[array.length];
		int pos = 0;
		for (int i = 0; i < array.length; i++) {
			String maj = array[i].toUpperCase();
			upercase[pos++] = maj;
		}
		return upercase;
	}

	public static String[] filterByLength(String[] array, int minLength) {
		int cont = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].length() >= minLength) {
				cont++;
			}
		}
		String[] result = new String[cont];
		int pos = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].length() >= minLength) {
				result[pos++] = array[i];
			}
		}
		return result;
	}

	public static String[] removeString(String[] array, String word) {
		int cont = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].equalsIgnoreCase(word)) {
				cont++;
			}
		}
		String[] result = new String[array.length - cont];
		int pos = 0;
		for (int i = 0; i < array.length; i++) {
			if (!array[i].equalsIgnoreCase(word)) {
				result[pos++] = array[i];
			}
		}
		return result;
	}

	public static int countByInitial(String[] array, String letter) {
		int cont = 0;
		char target = Character.toLowerCase(letter.charAt(0));
		for (int i = 0; i < array.length; i++) {
			if (Character.toLowerCase(array[i].charAt(0)) == target) {
				cont++;
			}
		}
		return cont;
	}

	public static String[] reverseStrings(String[] array) {
		String[] reversed = new String[array.length];
		for (int i = 0; i < array.length; i++) {
			String rev = "";
			for (int j = array[i].length() - 1; j >= 0; j--) {
				rev = rev + array[i].charAt(j);
			}
			reversed[i] = rev;
		}
		return reversed;
	}
}
