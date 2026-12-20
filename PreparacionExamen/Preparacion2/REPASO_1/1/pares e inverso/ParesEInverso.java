import java.util.Scanner;

public class ParesEInverso{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int cont = 0;
		int[] numeros = new int[8];
		
		for(int i = 0; i < numeros.length; i++){
			System.out.print("Numero de " + i + ":");
			numeros[i] = sc.nextInt();
			
			if(numeros[i]%2 == 0){
				cont++;
			}
		}
		System.out.print("con ");
		for(int primero = 0; primero < numeros.length;primero++){
			System.out.print(numeros[primero]);
		}
		System.out.print(" hay " + cont + " pares y en el inverso es ");
		for(int segundo = numeros.length-1; segundo >= 0; segundo--){
			System.out.print(numeros[segundo]);
		}
		System.out.println(".");
	}
}