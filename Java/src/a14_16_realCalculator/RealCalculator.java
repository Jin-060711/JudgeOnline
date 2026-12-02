package a14_16_realCalculator;

import java.util.Scanner;

public class RealCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number:");
        double x = sc.nextDouble();

        System.out.println("Enter the second number:");
        double y = sc.nextDouble();

        RealCalculator casio = new RealCalculator();

        System.out.println("Add = " + Math.round(casio.add(x, y) * 10000) / 10000.0);
        System.out.println("Subtract = " + Math.round(casio.subtract(x, y) * 10000) / 10000.0);
        System.out.println("Multiply = " + Math.round(casio.multiply(x, y) * 10000) / 10000.0);
        System.out.println("Divide = " + Math.round(casio.divide(x, y) * 10000) / 10000.0);
        System.out.println("Power = " + Math.round(casio.power(x, y) * 10000) / 10000.0);
        System.out.println("Minimum = " + casio.minimum(x, y));
        System.out.println("Maximum = " + casio.maximum(x, y));
    }

    public double add(double x, double y){
        return x + y;
    }
    public double subtract(double x, double y){
        return x - y;
    }
    public double multiply(double x, double y){
        return  x * y;
    }
    public double divide(double x, double y){
        return x / y;
    }
    public double power(double x, double y){
        return Math.pow(x, y);
    }
    public double minimum(double x, double y){
        return Math.min(x, y);
    }
    public double maximum(double x, double y){
        return Math.max(x, y);
    }
}
