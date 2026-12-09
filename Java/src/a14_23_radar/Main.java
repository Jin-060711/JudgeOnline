package a14_23_radar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter distance in meters:");
        int distance = sc.nextInt();

        System.out.println("Enter duration in seconds:");
        int durationSeconds = sc.nextInt();

        System.out.println("Enter Max permitted speed:");
        int maxSpeed = sc.nextInt();

        Radar radar = new Radar();
        float avgSpeed = radar.speed(distance, durationSeconds);
        float multa = radar.fine(distance, durationSeconds, maxSpeed);
        byte punts = radar.points(distance, durationSeconds, maxSpeed);

        System.out.printf("Average speed: %.2f%n", avgSpeed);
        System.out.println("Fine: " + multa);
        System.out.println("Points: " + punts);
    }
}
