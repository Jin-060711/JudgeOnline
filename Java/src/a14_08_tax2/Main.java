package a14_08_tax2;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Calculate tax from price");
        System.out.println("2. Calculate price with tax");
        System.out.println("3. Get tax from a price");
        System.out.println("Option:");
        int opt = sc.nextInt();
        System.out.println("Enter the price:");
        float price = sc.nextFloat();
        float resultat;

        if(opt == 1){
            resultat = Tax.tax(price);
            System.out.printf("Tax for %.2f is %.2f%n", price , resultat);
        }else if(opt == 2){
            resultat = Tax.priceWithTax(price);
            System.out.printf("Price with tax: %.2f%n", resultat);
        }else if(opt == 3){
            resultat = Tax.getTaxFromPrice(price);
            System.out.printf("Tax included in %.2f is %.2f%n", price, resultat);
        }
    }
}
