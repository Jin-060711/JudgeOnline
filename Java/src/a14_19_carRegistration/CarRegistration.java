package a14_19_carRegistration;

import java.util.Scanner;

public class CarRegistration {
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
    }
    
    public boolean isValid(String str) {
        if (str.length() != 7) {
            return false;
        }

        for (int i = 0; i < 4; i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        String prohibides = "AEIOUÑQÇ";
        for (int i = 4; i < 7; i++) {
            char c = str.charAt(i);
            if (c < 'A' || c > 'Z') {
                return false;
            }
            if (prohibides.indexOf(c) != -1) {
                return false;
            }
        }

        return true;
    }
}
