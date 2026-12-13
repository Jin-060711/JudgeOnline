package a15_08_splitEvenOdd;

import java.util.Scanner;

public class SplitEvenOdd {
    public static void main(String[] args) {
        int[] data = {1, 47, 11, 32, -60, 91, -34, 56, 77, 120, 240, -25, 16, 33, 145, 256};

        Scanner sc = new Scanner(System.in);
        System.out.println("Even? (enter true or false): ");
        boolean isEven = sc.nextBoolean();

        int[] result = splitEvenOdd(data, isEven);

        if (isEven) {
            System.out.print("Even numbers: ");
        } else {
            System.out.print("Odd numbers: ");
        }

        System.out.print("[");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static int[] splitEvenOdd(int[] data, boolean isEven) {
        int count = 0;
        for (int i = 0; i < data.length; i++) {
            int num = data[i];
            if (isEven) {
                if (num % 2 == 0) {
                    count++;
                }
            } else {
                if (num % 2 != 0) {
                    count++;
                }
            }
        }

        int[] result = new int[count];
        int index = 0;
        for (int i = 0; i < data.length; i++) {
            int num = data[i];
            if (isEven) {
                if (num % 2 == 0) {
                    result[index] = num;
                    index++;
                }
            } else {
                if (num % 2 != 0) {
                    result[index] = num;
                    index++;
                }
            }
        }

        return result;
    }
}
