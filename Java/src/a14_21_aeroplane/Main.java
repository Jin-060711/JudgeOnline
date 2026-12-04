package a14_21_aeroplane;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter distance in Km:");
        double distance = sc.nextDouble();
        System.out.println("Enter speed in Km/h:");
        double speed = sc.nextDouble();

        Aeroplane avio = new Aeroplane();
        //String res = avio.flightTime(distance, speed);

        System.out.println("Time: " + avio.flightTime(distance, speed));
    }
}