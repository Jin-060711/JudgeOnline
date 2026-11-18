package a11_04_guessPassword;

import java.util.Scanner;

public class GuessPassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Login as:");
        String login = sc.nextLine();

        int intentos = 1;
        boolean correcto = false;

        if(login.equalsIgnoreCase("admin")){
            System.out.println("admin@211.174.173.184's password:");
            String password = sc.nextLine();

            while(true){
                if(!password.equals("Fr34k!29$")){
                    System.out.println("admin@211.174.173.184's password:");
                    password = sc.nextLine();
                    intentos ++;
                }else{
                    correcto = true;
                    break;
                }
            }
        }else if(login.equalsIgnoreCase("root")){
            System.out.println("root@211.174.173.184's password:");
            String password = sc.nextLine();

            while(true){
                if(!password.equals("kL?Je45op")){
                    System.out.println("root@211.174.173.184's password:");
                    password = sc.nextLine();
                    intentos ++;
                }else{
                    correcto = true;
                    break;
                }
            }
        }else{
            System.out.println("This user does not exist!");
        }

        if(correcto){
            System.out.println("Welcome to Ubuntu 24.04.3 LTS. You have used "+ intentos + " attempts.");
        }
    }
}
