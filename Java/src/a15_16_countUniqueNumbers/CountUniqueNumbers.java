package a15_16_countUniqueNumbers;

public class CountUniqueNumbers {
    public static void main(String[] args) {
        int[] array = {1, 3, 5, 12, 25, 44, -3, 0, 3, 6, 4, 3, 22, 3, 5, 7};
        System.out.println(countUniqueNumbers(array)); // Mostra: 11
    }

    public static int countUniqueNumbers(int[] array) {
        int contador = 0;

        for (int i = 0; i < array.length; i++) {
            boolean existeix = false;

            for (int j = 0; j < i; j++) {
                if (array[i] == array[j]) {
                    existeix = true;
                    break; 
                }
            }

            if (!existeix) {
                contador++;
            }
        }
        return contador;
    }
}
