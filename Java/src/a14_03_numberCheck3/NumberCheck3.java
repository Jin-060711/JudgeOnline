package a14_03_numberCheck3;

import java.util.Scanner;

public class NumberCheck3 {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int number = askNumber("Enter number:");
        printMessage("NUMBER ANALYSIS PROGRAM");
        printNumber(number);

        //TODO: Cridem el mètode que comprova si és parell o senar
        String evenOdd = checkEvenOdd(number);
        if (evenOdd.equals("even")) {
            System.out.println("The number is even");
        } else {
            System.out.println("The number is odd");
        }

        //TODO: Cridem el mètode que mira si és positiu, negatiu o zero
        String sign = checkSign(number);
        if (sign.equals("positive")) {
            System.out.println("The number is positive");
        } else if (sign.equals("negative")) {
            System.out.println("The number is negative");
        } else {
            System.out.println("The number is zero");
        }

        //TODO: Cridem el mètode que compta quants dígits té el número
        int digits = checkDigits(number);
        if (digits == 1) {
            System.out.println("The number has 1 digit");
        } else {
            System.out.println("The number has " + digits + " digits");
        }

        //TODO: Cridem el mètode que comprova si el número és primer
        boolean prime = checkPrime(number);
        if (prime) {
            System.out.println("The number is a Prime number");
        } else {
            System.out.println("The number is not a Prime number");
        }

        printMessage("END OF PROGRAM");
    }

    //TODO: Aquest mètode només mostra per pantalla el text que li passem
    public static void printMessage(String text) {
        System.out.println(text);
    }

    //TODO: Aquest mètode mostra un missatge, llegeix un número de teclat i el retorna al main
    public static int askNumber(String text) {
        System.out.println(text);
        return scanner.nextInt();
    }

    //TODO: Mostra el número amb el format que demana l'exercici
    public static void printNumber(int number) {
        System.out.println("Number: " + number);
    }

    //TODO: Comprova si el número és parell o senar, retorna la paraula "even" o "odd"
    public static String checkEvenOdd(int number) {
        if (number % 2 == 0) {
            return "even";
        } else {
            return "odd";
        }
    }

    // TODO: Mira el signe del número: positiu, negatiu o zero i retorna el text corresponent
    public static String checkSign(int number) {
        if (number > 0) {
            return "positive";
        } else if (number < 0) {
            return "negative";
        } else {
            return "zero";
        }
    }

    // TODO: Treiem el signe negatiu amb Math.abs i comptem els dígits convertint-lo a text
    public static int checkDigits(int number) {
        int absNum = Math.abs(number);
        if (absNum == 0) {
            return 1;
        }
        int count = 0;
        while (absNum > 0) {
            absNum = absNum / 10;
            count++;
        }
        return count;
    }

    // TODO: Comprova si el número és primer
    public static boolean checkPrime(int number) {
        if (number <= 1) {
            return false;
        }
        // TODO: comprovem des del 2 fins un número abans del nostre valor
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
