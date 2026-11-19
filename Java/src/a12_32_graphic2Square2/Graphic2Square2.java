package a12_32_graphic2Square2;
import java.util.Scanner;
public class Graphic2Square2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of lines:");
        int numLin = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter character:");
        char ch = sc.next().charAt(0);

        //boolean primer = true;

        for(int fila = 0; fila < numLin; fila++){
            boolean primer = true;
            for(int col = 0; col < numLin; col++){
                if(primer){
                    System.out.print(ch);
                    primer = false;
                }else{
                    System.out.print(" "+ch);
                }
            }
            System.out.println();
        }
    }
}
