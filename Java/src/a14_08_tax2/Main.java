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

                if(opt == 1){
                    System.out.println("Type: " + TriangleUtils.typeOfTriangle(a, b, c));
                }else if(opt == 2){
                    System.out.println("Area: " + Math.round(TriangleUtils.area(a, b, c) * 10000) / 10000.0);
                }else if(opt == 3){
                    System.out.println("Perimeter: " + Math.round(TriangleUtils.perimeter(a, b, c) * 10000) / 10000.0);
                }else if(opt == 4){
                    System.out.println("Angle A = " + Math.round(TriangleUtils.angleA(a, b, c) * 10000) / 10000.0);
                    System.out.println("Angle B = " + Math.round(TriangleUtils.angleB(a, b, c) * 10000) / 10000.0);
                    System.out.println("Angle C = " + Math.round(TriangleUtils.angleC(a, b, c) * 10000) / 10000.0);
                }
            }
        } while(opt != 0);
    }
}