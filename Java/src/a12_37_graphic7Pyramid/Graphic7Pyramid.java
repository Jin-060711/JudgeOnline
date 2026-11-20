package a12_37_graphic7Pyramid;
import java.util.Scanner;

public class Graphic7Pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of lines:");
        int lines = sc.nextInt();

        System.out.println("Enter character:");
        char c = sc.next().charAt(0);

        for(int fila = 0; fila < lines; fila++){
            for(int espai = 0; espai < lines - fila - 1; espai++){
                System.out.print(" ");
            }
            for(int col = 0; col < 2*fila + 1; col++){
                System.out.print(c);
            }
            System.out.println();
        }
        sc.close();
    }
}