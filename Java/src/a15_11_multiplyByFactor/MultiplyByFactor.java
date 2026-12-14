package a15_11_multiplyByFactor;

import java.util.Scanner;

public class MultiplyByFactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = {21, 33, 45, 3, 12, -6, 12, 153, 211, 223, 15, 22, 43, -3, -6, 15};
        System.out.println("Enter factor:");
        int factor = sc.nextInt();

        MultiplyByFactor solucionat = new MultiplyByFactor();
        int[] resultat = solucionat.multiplyByFactor(array, factor);

        System.out.print("[");
        for (int i = 0; i < resultat.length; i++) {
            System.out.print(resultat[i]);
            if (i < resultat.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public int[] multiplyByFactor(int[] array, int factor){
        int[] resultat = new int[array.length];
        int index = 0;
        for(int i = 0; i < array.length; i++){
            resultat[index] = array[i] * factor;
            index++;
        }
        return resultat;
    }
}
