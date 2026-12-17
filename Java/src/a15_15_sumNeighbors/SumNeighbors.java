package a15_15_sumNeighbors;

import java.util.Scanner;

public class SumNeighbors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = {5, 12, 33, 15, 55, 23, 20, 10, 2, 14, 8, 2, 11, 22};
        int posicion = sc.nextInt();
        System.out.println(sumNeighbors(array, posicion));
    }
    public static int sumNeighbors(int[] array, int pos){
        if(pos < 0 || pos > array.length){
            return -1;
        }
        if(pos == 0){
            return array[0] + array[1];
        }
        if(pos == array.length -1){
            return array[pos -1] + array[pos];
        }

        return array[pos-1] + array[pos] + array[pos+1];
    }
}
