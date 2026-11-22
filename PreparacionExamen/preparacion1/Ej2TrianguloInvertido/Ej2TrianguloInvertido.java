import java.util.Scanner;
public class Ej2TrianguloInvertido{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("lines 2-14");
		int lines = sc.nextInt();
		
		while(lines < 2 || lines > 14){
			System.out.println("Invalid lines. try again:");
			System.out.println("lines 2-14");
			lines = sc.nextInt();
		}
		System.out.println("charcter:");
		char c = sc.next().charAt(0);
		
		for(int filas = 0; filas < lines; filas++){
			for(int col = lines; col > filas; col --){
				System.out.print(c);
			}
			System.out.println();
		}
	}
}