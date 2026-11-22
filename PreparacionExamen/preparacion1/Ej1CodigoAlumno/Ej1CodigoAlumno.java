import java.util.Scanner;

public class Ej1CodigoAlumno{
	public static void main (String[] arg){
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter studen code: ");
		String code = sc.nextLine();
		int contMaj = 0;
		int contDig = 0;
		
		while(code.isBlank()|| code.length() < 5 || code.length() > 10){
			System.out.println("Invaid code. Try again:");
			System.out.print("Enter studen code: ");
			code = sc.nextLine();
		}
		
		for(int i = 0; i < code.length(); i++){
			char c = code.charAt(i);
			
			if(Character.isUpperCase(c)){
				contMaj++;
			}else if(Character.isDigit(c)){
				contDig++;
			}
		}
		
		System.out.println("Valid code: " + code);
		System.out.println("Uppercase letters: " + contMaj);
		System.out.println("Digits: "+contDig);
	}
}