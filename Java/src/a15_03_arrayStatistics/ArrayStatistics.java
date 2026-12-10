
package a15_03_arrayStatistics;

import java.util.Scanner;

public class ArrayStatistics {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Enter number of items (greater than 0):");
        int num = sc.nextInt();

        while (num <= 0) {
            System.out.println("Enter number of items (greater than 0):");
            num = sc.nextInt();
        }

        double[] x = new double[num];

        for (int i = 0; i < x.length; i++) {
            System.out.println("Enter number [" + i + "]:");
            x[i] = sc.nextDouble();
        }

        System.out.println("Sum array = " + sumArray(x));
        System.out.println("Mean value = " + meanArray(x));
        System.out.println("Max value = " + maxValueArray(x));
        System.out.println("Min value = " + minValueArray(x));
    }

    public static double sumArray(double[] x) {
        double suma = 0;

        for (int i = 0; i < x.length; i++) {
            suma += x[i];
        }

        return suma;
    }

    public static double meanArray(double[] x) {
        return sumArray(x) / x.length;
    }

    public static double maxValueArray(double[] x) {
        double numMax = x[0];

        for (int i = 0; i < x.length; i++) {
            numMax = Math.max(numMax, x[i]);
        }

        return numMax;
    }

    public static double minValueArray(double[] x) {
        double numMin = x[0];

        for (int i = 0; i < x.length; i++) {
            numMin = Math.min(numMin, x[i]);
        }

        return numMin;
    }
}
