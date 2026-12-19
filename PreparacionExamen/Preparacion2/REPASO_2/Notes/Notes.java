package a00_00_ExercicisClasse;

import java.util.Scanner;

public class Notes {
	public static Scanner entrada = new Scanner(System.in);
	
	public static void main(String[] args) {
		//declarar vector amb 5 espais sense valors en
		//aquest cas a 0
		int [] llistaNotes = new int[5];
		
		System.out.println("Introdueix número de notes:");
		int numeroNotes = entrada.nextInt();
		//1. declarar vector
		System.out.println("*****PAS 1: declaració ******");
		int[] notes = new int[numeroNotes];
		//int[] notes = {4,6,7,3};
		//2. mostra valors del vector
		System.out.println("*****PAS 2: MOSTRA ******");
		mostra(notes);
		
		//3. omplir vector amb les notes entrat manualment
		System.out.println("*****PAS 3: OMPLIR VECTOR ******");
		omplirVector(notes);
		//4. mostrem notes introduïdes
		System.out.println("*****PAS 4: MOSTRA ******");
		mostra(notes);
		
		//5. modificar posició 2 amb un 8
		System.out.println("*****PAS 5: MODIFICA NOTA ******");
		modificaNota(notes, 2 , 8);
		
		System.out.println("*****PAS 6: MOSTRA ******");
		mostra(notes);
	}
	public static void modificaNota(int[] notes, int posicio, int valor) {
		notes[posicio] = valor;
	}
	
	public static void mostra(int[] vectorNotes) {
		for(int i = 0; i < vectorNotes.length; i++) {
			System.out.println("Valor cel·la["+i+"] -->"+vectorNotes[i]);
		}
	}
	
	public static void omplirVector(int[] vectorNotes) {
		for(int i=0; i < vectorNotes.length; i++) {
			System.out.println("Introdueix nota a la posició "+i+":");
			int nota = entrada.nextInt();
			vectorNotes[i] = nota;
		}
	}

}
