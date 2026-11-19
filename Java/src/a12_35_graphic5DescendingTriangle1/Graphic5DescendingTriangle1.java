package a12_35_graphic5DescendingTriangle1;

import java.util.Scanner;

public class Graphic5DescendingTriangle1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of lines:");
        int lines = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter character:");
        char c = sc.next().charAt(0);

        for(int fila = lines; fila > 0; fila--){
            for(int col = 0; col < fila; col++){
                System.out.print("a");
            }
            System.out.println();
        }
    }
}
