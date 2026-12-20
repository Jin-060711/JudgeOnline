package a15_21_sortNumbersArray;
import java.util.Scanner;

public class SortNumbersArray {
    public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of items (greater than 0):");
		int num = sc.nextInt();
		
		while(num <= 0){
			System.out.println("Enter number of items (greater than 0):");
			num = sc.nextInt();
		}
		int numeros[] = new int[num];
		int index = 0;
		int numArray = 0;
		for(int i = 0; i < num; i++){
			System.out.println("Enter number [" + i + "]:");
			numArray = sc.nextInt();
			numeros[index++] = numArray;
		}
		System.out.println("Choose the sorting order:");
		System.out.println("1. Ascending");
		System.out.println("2. Descending");
		System.out.println("Option?");
		int opt = sc.nextInt();
		
		SortNumbersArray result = new SortNumbersArray();
		int[] array = result.sortNumbersAsc(numeros);
		if(opt == 1){
			System.out.print("[");
			for(int i = 0; i < array.length; i++){
				System.out.print(array[i]);
				if(i < array.length-1){
					System.out.print(", ");
				}
			}
			System.out.println("]");
		}else if(opt == 2){
			array = result.sortNumbersDesc(numeros);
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
	
	public int[] sortNumbersAsc(int[] array){
		int[] ordenatAsc = new int[array.length];
		for(int i = 0; i < array.length; i++){
			ordenatAsc[i] = array[i];
		}
		for(int i = 0; i < ordenatAsc.length-1; i++){
			for(int j = 0; j < ordenatAsc.length-1-i; j++){
				if(ordenatAsc[j] > ordenatAsc[j + 1]){
					int aux = ordenatAsc[j];
					ordenatAsc[j] = ordenatAsc[j + 1];
					ordenatAsc[j + 1] = aux;
				}
			}
		}
		return ordenatAsc;
	}
	public int[] sortNumbersDesc(int[] array){
		int[] ordenatDesc = new int[array.length];
		for(int i = 0; i < array.length; i++){
			ordenatDesc[i] = array[i];
		}
		for(int i = 0; i < ordenatDesc.length-1; i++){
			for(int j = 0; j < ordenatDesc.length-1-i; j++){
				if(ordenatDesc[j] < ordenatDesc[j + 1]){
					int aux = ordenatDesc[j];
					ordenatDesc[j] = ordenatDesc[j + 1];
					ordenatDesc[j + 1] = aux;
				}
			}
		}
		return ordenatDesc;
	}
}
