import java.util.Scanner;
public class Rotacion {
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		int[] original = {1,2,3,4,5};
		System.out.print("numero? ");
		int k = sc.nextInt();
		
		System.out.print("{");
		for(int i = 0; i < original.length; i++){
			System.out.print(original[i]);
			if(i < original.length-1){
				System.out.print(", ");
			}
		}
		System.out.print("} con k = " + k + "da ");
		//Rotacion datos = new Rotacion();
		int[] posiciones = rotar(original,k);
		System.out.print("[");
		for(int j = 0; j < posiciones.length; j++){
			System.out.print(posiciones[j]);
			if(j < posiciones.length-1){
				System.out.print(", ");
			}
		}
		System.out.print("]");
	}
    static int[] rotar(int[] original, int k){
		int[] posicion = new int[original.length];
		int pasos = ((k % original.length) + original.length) % original.length;
		for(int i = 0; i < original.length; i++){
			int nuevaPos = (i + pasos) % original.length;
			posicion[nuevaPos] = original[i];
		}
		return posicion;
	}
}
