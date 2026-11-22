package a12_38_graphic8Rhombus;

import java.util.Scanner;

public class Graphic8Rhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of lines:");
        int lines = sc.nextInt();

        System.out.println("Enter character:");
        char c = sc.next().charAt(0);

        for(int fila = 0; fila < lines; fila++){
            int espais = lines - fila - 1;
            for(int e = 0; e < espais; e++){
                System.out.print(" ");
            }
            int caracters = fila * 2 + 1;
            for(int ch = 0; ch < caracters; ch++){
                System.out.print(c);
            }
            System.out.println();
        }

        for(int fila = lines - 2; fila >= 0; fila--){
            int espais = lines - fila - 1;
            for(int e = 0; e < espais; e++){
                System.out.print(" ");
            }
            int caracters = fila * 2 + 1;
            for(int ch = 0; ch < caracters; ch++){
                System.out.print(c);
            }
            System.out.println();
        }
    }
}