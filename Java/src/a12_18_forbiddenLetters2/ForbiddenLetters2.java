package a12_18_forbiddenLetters2;
import java.util.Scanner;
public class ForbiddenLetters2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a text:");
		String text = scanner.nextLine();

		String letters = "çñwzqx";

		String results = "";

        boolean especial = false;
		// Recorregut per text per comptar letters 
		for (int i = 0; i < text.length(); i++) {
		    // Cerca per letters per trobar si és prohibida
			for (int j = 0; j < letters.length(); j++) {								
				if (Character.toLowerCase(text.charAt(i)) == Character.toLowerCase(letters.charAt(j))) {
                    results += text.charAt(i);
                    especial = true;
					// Si és lletra prohibida cal sortir del bucle perquè ja s'ha trobat i no cal seguir comprovant		}	
                    break;
				}
			}
			// Actualitzar si cal results
		}
		// Mostrar resultats		
        if(especial){
            System.out.println("Text contains special letters");
            System.out.println("Forbidden letters:" + results);
        }else{
            System.out.println("Text does not contain special letters");
        }
	}
}