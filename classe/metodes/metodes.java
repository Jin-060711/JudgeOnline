import java.lang.reflect.Method;
import java.util.Scanner;

public class metodes {

    // metode suma
    public static void suma(){ //De classe == static
        int n1 = 10;
        int n2 = 20;
        System.out.println(n1 + n2); 
    }
    public static void main(String[] args) {
        /*
        //Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner("123 Avui fa bon dia");
        int num = sc2.nextInt();
        //sc.nextLine();
        System.out.println(num);
        */

        //Math.abs(-10);  --> classe.metode
        // "hola".length() --> static
        suma();
        suma();
        suma();

        //Math.sqrt(20);
        //Method.sqrt();
        /*
        metodes.suma();
        metodes.suma();
        metodes.suma();
        */
        // DRY = Don't Reoeat Yourself
        /*
        n1 = 10;
        n2 = 20;
        System.out.println(n1 + n2);

        n1 = 10;
        n2 = 20;
        System.out.println(n1 + n2);


        n1 = 10;
        n2 = 20;
        System.out.println(n1 + n2);
        */
    }
}
