package a12_17_forbiddenLetters1;
import java.util.Scanner;
public class ForbiddenLetters1 {
	public static void main(String[] args) {
		
        Scanner scanner = new Scanner (System.in);
		System.out.println("Enter a text:");
		String text = scanner.nextLine();

		String letters = "çñwzqx";

		text = text.toLowerCase();
		boolean especial = false;
		// Recorregut per text per comptar letters 
		for (int i = 0; i < text.length();i++){
		    // Cerca per letters per trobar si és prohibida
			for (int j = 0; j < letters.length(); j++) {									
				if (text.charAt(i) == letters.charAt(j)) {	
					// Si és lletra prohibida cal sortir del bucle perquè ja s'ha trobat i no cal seguir comprovant		}	
					especial = true;
				}
			}
		}
		// Mostrar resultats		
		if(especial){
			System.out.println("Text contains special letter");
		}else{
			System.out.println("Text does not contain special letters");
		}
	}
}