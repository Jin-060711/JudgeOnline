package a15_05_countValuesInArray;

import java.util.Scanner;

public class CountValuesInArray {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);

        double[] array = new double[10];

        for(int i = 0; i < array.length; i++){
            System.out.println("Enter number [" + i + "]:");
            array[i] = sc.nextDouble();
        }
        System.out.println("Number to search:");
        double value = sc.nextDouble();

        System.out.println(value + " appears " + countValues(array, value) + " times");
    }
    public static int countValues(double[] array, double value){
        int vegades = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] == value){
                vegades ++;
            }
        }
        return vegades;
    }
}

