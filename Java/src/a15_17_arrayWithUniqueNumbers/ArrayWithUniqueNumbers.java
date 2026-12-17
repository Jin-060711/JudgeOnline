package a15_17_arrayWithUniqueNumbers;

public class ArrayWithUniqueNumbers {
    public static void main(String[] args) {
        int[] array = {5, 12, 5, 12, 5, 10, 10, 2};
        int[] resultat1 = arrayWithUniqueNumbers(array);
        
        System.out.print("[");
        for(int i = 0; i<resultat1.length; i++){
            System.out.print(resultat1[i]);
            if(i<resultat1.length-1){
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static int countUniqueNumbers(int[] array){
        int contador = 0;

        for(int i = 0; i < array.length; i++){
            boolean existeix = false;
            for(int j = 0; j < i; j++){
                if(array[i] == array[j]){
                    existeix = true;
                    break;
                }
            }
            if(!existeix){
                contador++;
            }
        }
        return contador;
    }
    public static int[] arrayWithUniqueNumbers(int[] array){
        int mida = countUniqueNumbers(array);
        int[] nouArray = new int[mida];
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            boolean existeix = false;

            for (int j = 0; j < i; j++) {
                if (array[i] == array[j]) {
                    existeix = true;
                    break;
                }
            }

            if (!existeix) {
                nouArray[index] = array[i];
                index++;
            }
        }

        return nouArray;
    }
}
