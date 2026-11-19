package a12_33_graphic3AscendingTriangle1;
import java.util.Scanner;

public class Graphic3AscendingTriangle1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of lines:");
        int numLin = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter character:");
        char c = sc.next().charAt(0);

        for(int fila = 0; fila < numLin; fila++){
            for(int col = 0; col <= fila; col++){
                System.out.print(c);
            }
            System.out.println();
        }
    }
}