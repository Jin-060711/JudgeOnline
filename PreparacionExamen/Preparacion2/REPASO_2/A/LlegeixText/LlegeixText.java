package a00_00_ExercicisClasse;

import java.util.Scanner;

public class LlegeixText {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		//1.entrada de text
		System.out.println("******1.entrada de text*******");
		String text = entrada.nextLine();
		
		//2. recorre string (charAt) per veure els caracters
		//NO POR MUCHO MADRUGAR AMANECE MÁS TEMPRANO. --> .LENGTH (fi)
		//0123456789101112...
		System.out.println(text);
		for (int i = 0; i < text.length(); i++) {
			System.out.print(i);
		}
		System.out.println();
	
		//2.5 Crear instància
		LlegeixText frase = new LlegeixText();
		
		//3. static Compta vocals --> metodes( int)
		//int resultat = comptaVocals(frase);
		//System.out.println("Num vocals: "+resultat);
		System.out.println("Num vocals: " + frase.comptaVocals(text));
		//4. mostra text sense vocals --> void 
		System.out.println("Text sense vocals: " + frase.senseVocals(text));
		
		
		//5.crea vector de caracters --> vectors
		// [][][][][]
		//definició: _tipus__ [] _nomVariable___ = new tipus[tamany]  
		char[] vectorCaracters = new char[text.length()];
		
		//6. OMPLE VECTOR posa cada caracter en un espai de vector
		frase.ompleVector(vectorCaracters, text);
		System.out.print("Vector ple: ");
		frase.mostraVector(vectorCaracters);
		
		//7.recorre vector i treu vocals
		System.out.print("Vector sense vocals: ");
		for (int i = 0; i < vectorCaracters.length; i++) {
			if (!esVocal(vectorCaracters[i])) {
				System.out.print(vectorCaracters[i]);
			}
		}
		System.out.println();
		
	}

	//omple vector
	public void ompleVector(char[] vectorCaracters, String frase) {
		for (int i = 0; i < frase.length(); i++) {
			vectorCaracters[i] = frase.charAt(i);
		}
	}
	//imprimeix vector
	public void mostraVector(char[] vectorCaracters) {
		for (int i = 0; i < vectorCaracters.length; i++) {
			System.out.print(vectorCaracters[i]);
		}
		System.out.println();
	}
	
	public int comptaVocals(String frase) {	
		int cont = 0;
		for(int i = 0; i < frase.length(); i++){
			if(esVocal(frase.charAt(i))){
				cont++;
			}
		}
		return cont;
	}
		
	public String senseVocals(String frase) {
		String textSenseVocals = "";
		for(int i = 0; i < frase.length(); i++){
			if(!esVocal(frase.charAt(i))){
				textSenseVocals += frase.charAt(i);
			}
		}
		return textSenseVocals;
	}
	
		public static boolean esVocal(char c) {
		String vocals = "aeiouàèéíòóúü";
		char cMinuscula = Character.toLowerCase(c);
		for (int i = 0; i < vocals.length(); i++) {
			char voc = vocals.charAt(i);
			if (cMinuscula == voc) {
				return true;
			}
		}
		return false;
	}
}
