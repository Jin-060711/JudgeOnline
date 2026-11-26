package a14_03_numberCheck3;

import java.util.Scanner;

public class NumberCheck3 {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int number = askNumber("Enter number:");

        printMessage("NUMBER ANALYSIS PROGRAM");
        printNumber(number);

        String evenOdd = checkEvenOdd(number);
        if (evenOdd.equals("even")) {
            System.out.println("The number is even");
        } else {
            System.out.println("The number is odd");
        }

        String sign = checkSign(number);
        if (sign.equals("positive")) {
            System.out.println("The number is positive");
        } else if (sign.equals("negative")) {
            System.out.println("The number is negative");
        } else {
            System.out.println("The number is zero");
        }

        int digits = checkDigits(number);
        if (digits == 1) {
            System.out.println("The number has 1 digit");
        } else {
            System.out.println("The number has " + digits + " digits");
        }

        boolean prime = checkPrime(number);
        if (prime) {
            System.out.println("The number is a Prime number");
        } else {
            System.out.println("The number is not a Prime number");
        }

        printMessage("END OF PROGRAM");
    }

    public static void printMessage(String text) {
        System.out.println(text);
    }

    public static int askNumber(String text) {
        System.out.println(text);
        return scanner.nextInt();
    }

    public static void printNumber(int number) {
        System.out.println("Number: " + number);
    }

    public static String checkEvenOdd(int number) {
        if (number % 2 == 0) {
            return "even";
        } else {
            return "odd";
        }
    }

    public static String checkSign(int number) {
        if (number > 0) {
            return "positive";
        } else if (number < 0) {
            return "negative";
        } else {
            return "zero";
        }
    }

    public static int checkDigits(int number) {
        int absNum = Math.abs(number);
        return String.valueOf(absNum).length();
    }

    public static boolean checkPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
