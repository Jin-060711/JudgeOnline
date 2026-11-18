package a11_01_guessNumber;

import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numSecret = 7;
        int cont = 1;
        
        System.out.println("Enter number of attempts (grater than 1):");
        int intents = sc.nextInt();
        boolean encontrat = false;

        while (intents <= 1) {
            System.out.println("Enter number of attempts (grater than 1):");
            intents = sc.nextInt();
        }

        for (int i = 0; i < intents; i++) {
            System.out.println("Attempt " + cont + ": Enter your guess (1..10):");
            int number = sc.nextInt();

            while (number < 1 || number > 10) {
                System.out.println("Attempt " + cont + ": Enter your guess (1..10):");
                number = sc.nextInt();
            }
            cont++;
            if (number > numSecret) {
                System.out.print("Too high. ");
            } else if (number < numSecret) {
                System.out.print("Too low. ");
            } else {
                encontrat = true;
                break;
            }
        }

        if (encontrat) {
            System.out.println("Correct! You guessed the number.");
        } else {
            System.out.println("You lost! The secret number was " + numSecret + ".");
        }
    }
}
