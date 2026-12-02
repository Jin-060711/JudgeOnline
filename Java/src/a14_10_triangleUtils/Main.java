package a14_10_triangleUtils;

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static int opt;
    public static double a, b, c;

    public static void main(String[] args) {
        menu();
        pregunta();
        while (opt != 0) {
            switch (opt) {
                case 1:
                    String resultat = TriangleUtils.typeOfTriangle(a, b, c);
                    System.out.println("Type: " + resultat);
                    break;
                case 2:
                    double area = TriangleUtils.area(a, b, c);
                    System.out.println("Area: " + Math.round(area * 10000) / 10000.0);
                    break;
                case 3:
                    double perimeter = TriangleUtils.perimeter(a, b, c);
                    System.out.println("Perimeter: " + Math.round(perimeter * 10000) / 10000.0);
                    break;
                case 4:
                    double angleA = TriangleUtils.angleA(a, b, c);
                    double angleB = TriangleUtils.angleB(a, b, c);
                    double angleC = TriangleUtils.angleC(a, b, c);
                    System.out.println("Angle A = " + Math.round(angleA * 10000) / 10000.0);
                    System.out.println("Angle B = " + Math.round(angleB * 10000) / 10000.0);
                    System.out.println("Angle C = " + Math.round(angleC * 10000) / 10000.0);
                    break;
                default:
                    break;
            }
            menu();
            pregunta();
        }
    }
    public static void menu(){
        System.out.println("1. Type of triangle");
        System.out.println("2. Area");
        System.out.println("3. Perimeter");
        System.out.println("4. The three angles");
        System.out.println("0. Exit");
    }
    public static void pregunta(){
        System.out.println("Option?");
        opt = sc.nextInt();

        if (opt >= 1 && opt <= 4) {
            System.out.println("Enter side a:");
            a = sc.nextDouble();
            System.out.println("Enter side b:");
            b = sc.nextDouble();
            System.out.println("Enter side c:");
            c = sc.nextDouble();
        }
    }
}