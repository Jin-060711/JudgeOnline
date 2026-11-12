package a12_02_replaceSpaces;
import java.util.Scanner;
public class ReplaceSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = sc.nextLine();

        if(text.isBlank()){
            System.out.println("Text not entered");
        }else{
            String textEspall = "";
            for(int i = 0; i < text.length(); i++){
                if(text.charAt(i)==' '){
                    textEspall = text + "_";
                }else{
                    textEspall = text + text.charAt(i);
                }
            }
            System.out.println(textEspall);
        }
    }
}
