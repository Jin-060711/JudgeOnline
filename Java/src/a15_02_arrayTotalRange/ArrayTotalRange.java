package a15_02_arrayTotalRange;

import java.util.Scanner;

public class ArrayTotalRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = {25, 32, 10, 27, 65, 21, 12, 33, 54};

        System.out.println("Enter the first element:");
        int inici = sc.nextInt();

        System.out.println("Enter the last element:");
        int fi = sc.nextInt();

        if (inici < 0 || inici >= num.length) {
            System.out.println("First element is out of range.");
        }

        if (fi < 0 || fi >= num.length) {
            System.out.println("Last element is out of range.");
        }

        if (inici >= 0 && inici < num.length && fi >= 0 && fi < num.length) {
            int suma = 0;
            boolean primer = true;
            String array = "";

            for (int i = inici; i <= fi; i++) {
                suma += num[i];

                if (primer) {
                    array += num[i];
                    primer = false;
                } else {
                    array += ", " + num[i];
                }
            }

            System.out.println("Range values: " + array);
            System.out.println("Total: " + suma);
        }
    }
}
