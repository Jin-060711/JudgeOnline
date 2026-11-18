package a11_05_tokenAnalyzer;

import java.util.Scanner;

public class TokenAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int suspiciousToken = 0;

        int smallCount = 0;
        String smallList = "";

        int bigCount = 0;
        String bigList = "";

        int rejectedCount = 0;
        String rejectedList = "";

        while (true) {
            System.out.println("Enter Token ID:");
            int token = sc.nextInt();

            if (token >= 64500 && token <= 66700) {
                suspiciousToken = token;
                break;
            }

            if (token <= 1000) {
                if (rejectedCount == 0) {
                    rejectedList += token;
                } else {
                    rejectedList += ", " + token;
                }
                rejectedCount++;
                continue;
            }

            if (token < 100000) {
                if (smallCount == 0) {
                    smallList += token;
                } else {
                    smallList += ", " + token;
                }
                smallCount++;
            } else {
                if (bigCount == 0) {
                    bigList += token;
                } else {
                    bigList += ", " + token;
                }
                bigCount++;
            }
        }

        System.out.println();
        System.out.println("Analysis statistics:");
        System.out.println("AI ALERT! Suspicious token detected: " + suspiciousToken);

        if (smallCount > 0) {
            System.out.println("Tokens smaller than 100000: " + smallCount + " (" + smallList + ")");
        } else {
            System.out.println("Tokens smaller than 100000: 0");
        }

        if (bigCount > 0) {
            System.out.println("Tokens bigger or equal than 100000: " + bigCount + " (" + bigList + ")");
        } else {
            System.out.println("Tokens bigger or equal than 100000: 0");
        }

        if (rejectedCount > 0) {
            System.out.println("Rejected tokens: " + rejectedCount + " (" + rejectedList + ")");
        } else {
            System.out.println("Rejected tokens: 0");
        }
    }
}
