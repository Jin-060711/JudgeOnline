package a14_10_triangleUtils;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opt;

        do {
            System.out.println("1. Type of triangle");
            System.out.println("2. Area");
            System.out.println("3. Perimeter");
            System.out.println("4. The three angles");
            System.out.println("0. Exit");
            System.out.println("Option?");
            opt = sc.nextInt();

            if(opt != 0){
                System.out.println("Enter side a:");
                double a = sc.nextDouble();

                System.out.println("Enter side b:");
                double b = sc.nextDouble();

                System.out.println("Enter side c:");
                double c = sc.nextDouble();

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
            }
        } while(opt != 0);
    }   
}