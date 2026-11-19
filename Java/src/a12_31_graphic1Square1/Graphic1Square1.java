package a12_31_graphic1Square1;

import java.util.Scanner;

public class Graphic1Square1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of lines:");
        int numLin = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter character:");
        char ch = sc.next().charAt(0);

        for(int fila = 0; fila <= numLin; fila++){
            for(int col = 0; col <= numLin; col++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
