package a12_08_countUpperLowerCase;

import java.util.Scanner;

public class CountUpperLowerCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a text:");
        String text = sc.nextLine();

        if(text.isEmpty()){
            System.out.println("Text not entered");
        }else{
            int countUpperCase = 0;
            int countLowerCase = 0;

            for(int i = 0; i < text.length(); i++){
                char ch = text.charAt(i);

                if(Character.isUpperCase(ch)){
                    countUpperCase ++;
                }else if(Character.isLowerCase(ch)){
                    countLowerCase ++;
                }
            }
            System.out.println("Uppercase = " + countUpperCase);
            System.out.println("Lowercase = " + countLowerCase);
        }
    }
}
