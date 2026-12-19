import java.util.Scanner;

public class Ej3DigitosPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter positive number: ");
        int num = sc.nextInt();

        while (num <= 0) {
            System.out.println("Invalid number. Try again:");
            System.out.print("Enter positive number: ");
            num = sc.nextInt();
        }

        int contEve = 0;
        int sumOdd = 0;
        boolean eve = (num % 10) % 2 == 0; 

        while (num > 0) {
            int digito = num % 10;
            
            if (digito % 2 == 0) {
                contEve++;
            } else {
                sumOdd += digito;
            }
            
            num = num / 10;
        }

        System.out.println("Even digits count: " + contEve);
        System.out.println("Sum odd digits: " + sumOdd);
        System.out.println("Last digit even: " + eve);
    }
}
