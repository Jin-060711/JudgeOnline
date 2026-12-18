import java.util.Scanner;

public class ValidadorDeContrasenyas{
	public static void main (String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter password: ");
		String pass = sc.nextLine();
		
		while(pass.length() < 6 || pass.length() > 12){
			System.out.print("Enter password:");
			pass = sc.nextLine();
		}
		int uppercase = 0;
		int lowercase = 0;
		int digits = 0;
		int symbols = 0;
		boolean secure = false;
		
		for(int i = 0; i < pass.length(); i++){
			char c = pass.charAt(i);
			if(Character.isUpperCase(c)){
				uppercase ++;
			}else if(Character.isLowerCase(c)){
				lowercase ++;
			}else if(Character.isDigit(c)){
				digits ++;
			}else{
				symbols ++;
			}
		}
		if(uppercase >= 1 && digits >= 1){
			secure = true;
		}else{
			secure = false;
		}
		System.out.println("Uppercase: " + uppercase);
		System.out.println("Lowercase: " + lowercase);
		System.out.println("Digits: " + digits);
		System.out.println("Symbols: " + symbols);
		System.out.println("Secure: " + secure);
	}
	
}