package a12_34_graphic4AscendingTriangle2;

import java.util.Scanner;

public class Graphic4AscendingTriangle2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of lines:");
        int lines = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter character:");
        char c = sc.next().charAt(0);

        for(int fila = 0; fila < lines; fila++){
            for(int colEsp = 0; colEsp < lines - fila - 1; colEsp++){
                System.out.print(" ");
            }
            for(int col = 0; col <= fila; col++){
                System.out.print(c);
            }
            System.out.println("");
        }
   }
}
