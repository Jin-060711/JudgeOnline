package a12_19_forbiddenLetters3;

import java.util.Scanner;

public class ForbiddenLetters3 {
	public static void main(String[] args) {
		
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a text:");
		String text = scanner.nextLine();

		String letters = "çñwzqx";

		String results = "";

        boolean prohibida = false;
        boolean existeix = false;

		// Cerca per text per trobar si text conté alguna lletra prohibida
		for (int i = 0; i < text.length(); i++) {
            prohibida = false;

		    // Cerca per letters per trobar si és prohibida
			for (int j = 0; j < letters.length(); j++) {				
				// Si és lletra prohibida cal sortir del bucle perquè ja s'ha trobat i no cal seguir comprovant				
				if (Character.toLowerCase(text.charAt(i)) == Character.toLowerCase(letters.charAt(j))) {	
					prohibida = true;
                    break;
				}
			}
			// Si és lletra prohibida
			if (prohibida){
                existeix = false;
				// Cerca si està a results per afegir-la si no hi és	
				for (int o = 0; o < results.length(); o++) {					
					// Si la lletra prohibida està a results, ja podem sortir del bucle
					if (results.charAt(o) == Character.toLowerCase(text.charAt(i))) {						
						existeix = true;
                        break;	
					}
				}
				// Si la lletra prohibida no està a results, afegir-la
				if (!existeix) {						
					results += Character.toLowerCase(text.charAt(i));
				}
			}
		}
		// Mostrar resultats		
        if(results.length() > 0){
            System.out.println("Text contains special letters");
            System.out.println("Forbidden letters: " + results);
        }else{
            System.out.println("Text does not contain special letters");
        }
	}
}
