package a15_06_multiplesFinder;

import java.util.Scanner;

public class MultiplesFinder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of items (greater than 0): ");
        int vegades = sc.nextInt();

        while (vegades <= 0) {
            System.out.println("Enter number of items (greater than 0): ");
            vegades = sc.nextInt();
        }

        int[] array = new int[vegades];

        for (int i = 0; i < array.length; i++) {
            System.out.println("Enter number [" + i + "]: ");
            array[i] = sc.nextInt();
        }

        System.out.println("Enter the number to find multiples of: ");
        int multiple = sc.nextInt();

        int[] resultat = multiplesFinder(array, multiple);

        System.out.print("[");
        for (int i = 0; i < resultat.length; i++) {
            System.out.print(resultat[i]);
            if (i < resultat.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static int[] multiplesFinder(int[] array, int multiple) {
        int comptador = 0;

        for (int i = 0; i < array.length; i++) {
            if (multiple != 0 && array[i] % multiple == 0) {
                comptador++;
            }
        }

        int[] llistaMultiples = new int[comptador];
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            if (multiple != 0 && array[i] % multiple == 0) {
                llistaMultiples[index] = array[i];
                index++;
            }
        }

        return llistaMultiples;
    }
}
