import java.util.Scanner;

public class Examen3{
		public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double[] values = {12.5, 8.75, 15.0, 8.75, -3.59, 0, 21.25, 12.5, 6.9, 18.5, 8.75, 39.9};
		
		Examen3 v = new Examen3();
		int option;
		double num = 0;
		double max = 0;
		double min = 0;
		double[] arraydouble;

		do {
			System.out.println();
			v.mostra(values);
			menu();
			System.out.print("Option: ");
			option = sc.nextInt();

			while (option < 0 || option > 7) {
				System.out.print("Invalid option. Choose again: ");
				option = sc.nextInt();
			}

			switch (option) {
				case 1:
					System.out.printf("La mitjana es: %.2f%n", v.calculaMitjana(values));
					break;
				case 2:
					System.out.printf("El segon maxim es: %.2f%n", v.segonMaxim(values));
					break;
				case 3:
					System.out.println("Numero maximo:");
					num = sc.nextDouble();
					System.out.println("Hay " + v.comptaMenorsQue(values, num) + " numeros menores que " + num);
					break;
				case 4:
					System.out.println("Maximo:");
					max = sc.nextDouble();
					System.out.println("Minimo:");
					min = sc.nextDouble();
					arraydouble = v.valorsEnRang(values, min, max);
					v.mostra(arraydouble);
					break;
				case 5:
					System.out.println("Numero:");
					num = sc.nextDouble();
					System.out.println("Numero mas cercano es: " + v.trobaMesProper(values, num));
					break;
				case 6:
					System.out.println("Divisor:");
					int divisor = sc.nextInt();
					arraydouble = v.divideix(values, divisor);
					if (arraydouble == null) {
						System.out.println("Cannot divide by zero");
					} else {
						v.mostra(arraydouble);
					}
					break;
				case 7:
					arraydouble = v.arrodoneixUnDecimal(values);
					v.mostra(arraydouble);
					break;
				case 0:
					System.out.println("Adéu!");
					break;
			}
		} while (option != 0);
	}

	public static void menu(){
		System.out.println("1.Calcular la media");
		System.out.println("2.Buscar el segundo valor más grande");
		System.out.println("3.Contar valores menores que un número");
		System.out.println("4.Crear un vector con los valores de un rango");
		System.out.println("5.Buscar el valor más cercano a un número");
		System.out.println("6.Dividir los valores entre un entero");
		System.out.println("7.Redondear los valores a un decimal");
		System.out.println("0.Salir");
	}
	public void mostra(double[] array){
		if(array.length == 0){
			System.out.println("[]");
		}else{
			System.out.print("[");
			for(int i = 0; i < array.length; i++){
				System.out.print(array[i]);
				if(i < array.length-1){
					System.out.print(", ");
				}
			}
			System.out.println("]");
		}
	}
	public double calculaMitjana(double[] array){
		double suma = 0;
		int cont = 0;
		for(int i = 0; i < array.length; i++){
			suma += array[i];
			cont++;
		}
		return suma /(double)cont;
	}
		public double segonMaxim(double[] array) {
		double max = -Double.MAX_VALUE;
		double segonMax = -Double.MAX_VALUE;
		for (int i = 0; i < array.length; i++) {
			if (array[i] > max) {
				segonMax = max;
				max = array[i];
			} else if (array[i] > segonMax && array[i] < max) {
				segonMax = array[i];
			}
		}
		return segonMax;
	}

	public int comptaMenorsQue(double[] array, double number) {
		int cont = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] < number) {
				cont++;
			}
		}
		return cont;
	}

	public double[] valorsEnRang(double[] array, double min, double max) {
		if (min > max) {
			return new double[0];
		}
		int cont = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] >= min && array[i] <= max) {
				cont++;
			}
		}
		double[] minMax = new double[cont];
		int pos = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] >= min && array[i] <= max) {
				minMax[pos++] = array[i];
			}
		}
		return minMax;
	}

	public double trobaMesProper(double[] array, double number) {
		double cerca = array[0];
		double minDist = Math.abs(array[0] - number);
		for (int i = 1; i < array.length; i++) {
			double dist = Math.abs(array[i] - number);
			if (dist < minDist) {
				minDist = dist;
				cerca = array[i];
			}
		}
		return cerca;
	}

	public double[] arrodoneixUnDecimal(double[] array) {
		double[] unDec = new double[array.length];
		int pos = 0;
		for (int i = 0; i < array.length; i++) {
			unDec[pos++] = Math.round(array[i] * 10.0) / 10.0;
		}
		return unDec;
	}
