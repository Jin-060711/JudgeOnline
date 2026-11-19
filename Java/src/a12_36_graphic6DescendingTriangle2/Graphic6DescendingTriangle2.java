package a12_36_graphic6DescendingTriangle2;

import java.util.Scanner;

public class Graphic6DescendingTriangle2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of lines:");
        int lines = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter character:");
        char c = sc.next().charAt(0);

        for(int fila = 0; fila < lines; fila++) {
            System.out.print("H");
            for(int colEsp = 0; colEsp < fila -lines-1;colEsp++){
                System.out.print("o");
            }
            /*
            for(int colN = 0; colN < colN; colN ++) {
            System.out.print(c);
         }
*/
         System.out.println("");
      }
    }
    
}
