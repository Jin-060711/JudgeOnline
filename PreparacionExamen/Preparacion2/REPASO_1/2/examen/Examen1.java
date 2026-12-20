import java.util.Scanner;

public class Examen1 {
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Introdueix número de notes:");
		int numeroNotas = sc.nextInt();

		while (numeroNotas < 1) {
			System.out.println("Introdueix número de notes:");
			numeroNotas = sc.nextInt();
		}

		Examen1 alumne = new Examen1();
		int[] notes = new int[numeroNotas];

		System.out.println("*****PAS 1: OMPLIR ******");
		alumne.omplirVector(notes);

		System.out.println("*****PAS 2: MOSTRAR ******");
		alumne.mostra(notes);

		System.out.println("*****PAS 3: MITJANA ******");
		System.out.println("Mitjana = " + alumne.calculaMitjana(notes));

		System.out.println("*****PAS 4: APROVATS ******");
		System.out.println("Aprovats = " + alumne.comptaAprovats(notes));

		System.out.println("*****PAS 5: POSICIO MAX ******");
		System.out.println("Posicio nota max = " + alumne.posicioMaxim(notes));

		System.out.println("*****PAS 6: MODIFICAR ******");
		boolean cambiat = alumne.modificaNota(notes, 2, 8);
		if (!cambiat) {
			System.out.println("No s'ha pogut modificar");
		} else {
			alumne.mostra(notes);
		}

		System.out.println("*****PAS 7: INVERTIR ******");
		int[] invertit = alumne.invertirVector(notes);
		alumne.mostra(invertit);
	}

	public void omplirVector(int[] notes) {
		int nota = 0;
		for (int i = 0; i < notes.length; i++) {
			System.out.println("Introdueix nota a la posició " + i + ":");
			nota = sc.nextInt();

			while (nota < 0 || nota > 10) {
				System.out.println("Introdueix nota a la posició " + i + ":");
				nota = sc.nextInt();
			}
			notes[i] = nota;
		}
	}

	public void mostra(int[] notes) {
		for (int i = 0; i < notes.length; i++) {
			System.out.println("Valor cel·la[" + i + "] -->" + notes[i]);
		}
	}

	public double calculaMitjana(int[] notes) {
		int suma = 0;
		for (int i = 0; i < notes.length; i++) {
			suma += notes[i];
		}
		return (double) suma / notes.length;
	}

	public int comptaAprovats(int[] notes) {
		int aprovat = 0;
		for (int i = 0; i < notes.length; i++) {
			if (notes[i] >= 5) {
				aprovat++;
			}
		}
		return aprovat;
	}

	public int posicioMaxim(int[] notes) {
		int posMax = 0;
		for (int i = 1; i < notes.length; i++) {
			if (notes[i] > notes[posMax]) {
				posMax = i;
			}
		}
		return posMax;
	}

	public boolean modificaNota(int[] notes, int posicio, int valor) {
		if (posicio < 0 || posicio >= notes.length || valor < 0 || valor > 10) {
			return false;
		}
		notes[posicio] = valor;
		return true;
	}

	public int[] invertirVector(int[] notes) {
		int[] notaInv = new int[notes.length];
		int pos = 0;
		for (int i = notes.length - 1; i >= 0; i--) {
			notaInv[pos++] = notes[i];
		}
		return notaInv;
	}
}
