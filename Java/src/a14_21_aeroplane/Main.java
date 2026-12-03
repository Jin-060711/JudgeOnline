package a14_21_aeroplane;

import java.util.Scanner;

import a14_19_carRegistration.CarRegistration;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter car registration: ");
        String matricula = sc.nextLine();

        CarRegistration cr = new CarRegistration();

        if (cr.isValid(matricula)) {
            System.out.println("VALID");
        } else {
            System.out.println("NOT VALID");
        }
        sc.close();
    }
}
