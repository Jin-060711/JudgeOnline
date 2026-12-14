package a15_10_arrayRangeExtractor;

import java.util.Scanner;

public class ArrayRangeExtractor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] array = {"Iron Man","Captain America","Hulk","Spider-Man","Thor","Black Widow","Wolverine","Deadpool","Doctor Strange","Black Panther"
        };

        System.out.println("Enter from: ");
        int from = sc.nextInt();
        System.out.println("Enter to: ");
        int to = sc.nextInt();

        ArrayRangeExtractor solucionat = new ArrayRangeExtractor();
        String[] resultat = solucionat.extractRange(array, from, to);

        System.out.print("[");
        for (int i = 0; i < resultat.length; i++) {
            System.out.print(resultat[i]);
            if (i < resultat.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

    }

    public String[] extractRange(String[] array, int from, int to) {
        int inici = Math.min(from, to);
        int fin = Math.max(from, to);

        if (inici < 0) {
            inici = 0;
        }
        if (fin >= array.length) {
            fin = array.length - 1;
        }

        if (inici > fin) {
            return new String[0];
        }

        String[] result = new String[fin - inici + 1];
        int index = 0;

        for (int i = inici; i <= fin; i++) {
            result[index] = array[i];
            index++;
        }

        return result;
    }
}
