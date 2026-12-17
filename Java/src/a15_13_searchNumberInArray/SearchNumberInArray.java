package a15_13_searchNumberInArray;

import java.util.Scanner;

public class SearchNumberInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = {1, 3, 5, 12, 25, 44, -3, 0, 3, 6, 4, 3, 22, 3, 5, 7};

        System.out.println("1. Find first position");
        System.out.println("2. Find all positions");
        
        System.out.println("Option:");
        int option = sc.nextInt();

        System.out.println("Enter number to find:");
        int number = sc.nextInt();
        
        SearchNumberInArray resultat1 = new SearchNumberInArray();
        SearchNumberInArray resultat2 = new SearchNumberInArray();

        if(option == 1){
            System.out.println(resultat1.findFirstPosition(array, number));
        }else{
            int[] position = resultat2.findAllPositions(array, number);
            
            System.out.print("[");
            for(int i = 0; i < position.length; i++){
                System.out.print(position[i]);
                if(i<position.length-1){
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
        
    }

    public int findFirstPosition(int[] array, int number){
        for (int i = 0; i < array.length; i++) {
            if(array[i] == number){
                return i;
            }
        }
        return -1;
    }

    public int[] findAllPositions(int[] array, int number){
        int index = 0;
        int cont = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] == number){
                cont++;
            }
        }
        int[] position = new int[cont];
        for(int i = 0; i < array.length-1; i++){
            if(array[i] == number){
                position[index++] = i;
            }
        }
        return position;
    }
}
