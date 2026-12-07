package a14_33_slotMachine;

import java.util.Locale;
import java.util.Scanner;

public class SlotMachine {

    public static Scanner scanner = new Scanner(System.in).useLocale(Locale.UK);
    public static final int BET = 10;
    public static int moneyMachine = 1000;
    public static int moneyPlayer = 100;

    public static byte menu() {
        byte option;

        System.out.print("MENU: 1. Insert Coin / 0. Quit. Choose option: ");
        option = scanner.nextByte();

        while (option != 0 && option != 1) {
            System.out.print("MENU: 1. Insert Coin / 0. Quit. Choose option: ");
            option = scanner.nextByte();
        }

        return option;
    }

    public static byte randomFruit() {
        int number = (int) (Math.random() * 11) + 1;

        if (number <= 10) {
            return (byte) ((number - 1) / 2 + 1);
        } else {
            return 6;
        }
    }

    public static String figure(byte val) {
        switch (val) {
            case 1:
                return "STRAWBERRY";
            case 2:
                return "BANANA";
            case 3:
                return "APPLE";
            case 4:
                return "LEMON";
            case 5:
                return "WATERMELON";
            case 6:
                return "STAR";
            default:
                return "UNKNOWN";
        }
    }

    public static boolean isTwoFruits(byte fruit1, byte fruit2, byte fruit3) {
        boolean twoEqual = (fruit1 == fruit2 && fruit1 != fruit3)
                || (fruit1 == fruit3 && fruit1 != fruit2)
                || (fruit2 == fruit3 && fruit2 != fruit1);

        boolean noStar = fruit1 != 6 && fruit2 != 6 && fruit3 != 6;

        return twoEqual && noStar;
    }

    public static boolean isTwoFruitsOneStar(byte fruit1, byte fruit2, byte fruit3) {
        boolean twoEqual = (fruit1 == fruit2 && fruit1 != fruit3)
                || (fruit1 == fruit3 && fruit1 != fruit2)
                || (fruit2 == fruit3 && fruit2 != fruit1);

        boolean oneStar = (fruit1 == 6 && fruit2 != 6 && fruit3 != 6)
                || (fruit2 == 6 && fruit1 != 6 && fruit3 != 6)
                || (fruit3 == 6 && fruit1 != 6 && fruit2 != 6);

        return twoEqual && oneStar;
    }

    public static boolean isThreeFruits(byte fruit1, byte fruit2, byte fruit3) {
        return fruit1 == fruit2
                && fruit2 == fruit3
                && fruit1 != 6;
    }

    public static boolean isTwoStars(byte fruit1, byte fruit2, byte fruit3) {
        int stars = 0;

        if (fruit1 == 6) stars++;
        if (fruit2 == 6) stars++;
        if (fruit3 == 6) stars++;

        return stars == 2;
    }

    public static boolean isThreeStars(byte fruit1, byte fruit2, byte fruit3) {
        return fruit1 == 6 && fruit2 == 6 && fruit3 == 6;
    }

    public static String result(byte fruit1, byte fruit2, byte fruit3) {
        if (isThreeStars(fruit1, fruit2, fruit3)) {
            return "THREE STARS";
        }

        if (isThreeFruits(fruit1, fruit2, fruit3)) {
            return "THREE FRUITS";
        }

        if (isTwoFruitsOneStar(fruit1, fruit2, fruit3)) {
            return "TWO FRUITS ONE STAR";
        }

        if (isTwoStars(fruit1, fruit2, fruit3)) {
            return "TWO STARS";
        }

        if (isTwoFruits(fruit1, fruit2, fruit3)) {
            return "TWO FRUITS";
        }

        return "NOTHING";
    }

    public static int prize(String result) {
        switch (result) {
            case "TWO FRUITS":
                return BET;
            case "TWO FRUITS ONE STAR":
                return BET * 3;
            case "TWO STARS":
                return BET * 4;
            case "THREE FRUITS":
                return BET * 5;
            case "THREE STARS":
                return BET * 11;
            default:
                return 0;
        }
    }

    public static void play(byte fruit1, byte fruit2, byte fruit3) {
        String resultText = result(fruit1, fruit2, fruit3);
        int prizeMoney = prize(resultText);

        moneyPlayer -= BET;
        moneyMachine += BET;

        moneyPlayer += prizeMoney;
        moneyMachine -= prizeMoney;

        System.out.print("Result: ");
        System.out.print(figure(fruit1) + " ");
        System.out.print(figure(fruit2) + " ");
        System.out.print(figure(fruit3) + " ");
        System.out.println(resultText + " -> " + prizeMoney);

        System.out.println("Money user: " + moneyPlayer + " Money machine: " + moneyMachine);
    }

    public static void main(String args) {
        while (moneyPlayer >= BET && moneyMachine >= BET * 11) {
            byte option = menu();

            if (option == 0) {
                System.out.println("BYE!");
                break;
            }

            byte fruit1 = randomFruit();
            byte fruit2 = randomFruit();
            byte fruit3 = randomFruit();

            play(fruit1, fruit2, fruit3);
        }

        if (moneyPlayer < BET) {
            System.out.println("Not enough money to play!");
        } else if (moneyMachine < BET * 11) {
            System.out.println("The machine does not have enough money!");
        }
    }
}
