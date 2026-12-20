import java.util.Scanner;

public class Examen2{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		String text = sc.nextLine();
		
		char[] array = new char[text.length()];
		
	}
	public static boolean esConsonant(char c){
		String vocals = "aeiou!?_ @#~€¬|";
		for (int i = 0; i < vocals.length(); i++){
			char voc = vocals.charAt(i);
			c = Character.toLowerCase(c);
			if(voc == c){
				return false;
			}
		}
		return true;
	}
	public int comptaConsonants(String frase){
		int cont = 0;
		for(int i = 0; i < frase.length();i++){
			char c = frase.charAt(i);
			boolean consonante = esConsonant(c);
			if(consonante){
				cont ++;
			}
		}
		return cont;
	}
	public int comptaLletra(String frase, char lletra){
		int cont = 0;
		for(int i = 0; i < frase.length(); i++){
			char c = frase.charAt(i);
			c = Character.toLowerCase(c);
			lletra = Character.toLowerCase(lletra);
			if(c == lletra){
				cont++;
			}
		}
		return cont;
	}
	public String senseEspais(String frase){
		String sinEspacio = "";
		for(int i = 0; i < frase.length(); i++){
			char c = frase.charAt(i);
			if(c != ' '){
				sinEspacio += c;
			}
		}
		return sinEspacio;
	}
	public String invertirText(String frase){
		String fraseReves = "";
		for(int i = frase.length()-1; i >= 0; i--){
			char c = frase.charAt(i);
			fraseReves += c;
		}
		return fraseReves;
	}
	public boolean esPalindrom(String frase){
		if(frase.equalsIgnoreCase(invertirText(frase))){
			return true;
		}else{
			return false;
		}
	}
	public void ompleVector(char[] v, String frase){
		int pos = 0;
		for(int i = 0; i < frase.length(); i++){
			v[pos++] = frase.charAt(i);
		}
	}
	public void mostraVector(char[] v){
		System.out.print("[");
		for(int i = 0; i < v.length; i++){
			System.out.print(v[i]);
			if(i<v.length-1){
				System.out.print(", ");
			}
		}
		System.out.println("]");
	}
	//no se hacer lo de contar espacios
	
	public int[] comptaCadaVocal(String frase){
		int contA = 0;
		int contE = 0;
		int contI = 0;
		int contO = 0;
		int contU = 0;
		for(int i = 0; i < frase.length(); i++){
			char c = frase.charAt(i);
			c = Character.toLowerCase(c);
			if(c == 'a'){
				contA ++;
			}else if(c == 'e'){
				contE ++;
			}else if(c == 'i'){
				contI ++;
			}else if(c == 'o'){
				contO ++;
			}else if(c == 'u'){
				contU ++;
			}
		}
		int[] vocal = new int[5];
		vocal[0] = contA;
		vocal[1] = contE;
		vocal[2] = contI;
		vocal[3] = contO;
		vocal[4] = contU;
		return vocal;
		
	}
}