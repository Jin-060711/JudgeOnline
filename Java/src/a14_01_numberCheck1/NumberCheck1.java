package a14_01_numberCheck1;

public class NumberCheck1{

    public static int number = 12343;

    public static void main(String[] args) {
        printTitle();
        printNumber();
        checkEvenOdd();
        checkSign();
        checkDigits();
        checkPrime(number); // Pasa el parametre que inicialitza amb un nombre
        printEndMessage();
    }

    public static void printTitle() {
        System.out.println("NUMBER ANALYSIS PROGRAM");
    }

    public static void printNumber() {
        System.out.println("Number: " + number);
    }

    public static void checkEvenOdd() {
        if(number%2 == 0){
            System.out.println("The number is even");
        }else{
            System.out.println("The number is odd");
        }
    }

    public static void checkSign() {
        if(number < 0){
            System.out.println("The number is negative");
        }else if(number > 0){
            System.out.println("The number is positive");
        }else{
            System.out.println("The number is zero");
        }
    }

    public static void checkDigits() {
        /*
        int cont = 0;
        String numberString = number + "";
        //Integer.toString(number);
        for(int i = 0; i < numberString.length(); i++){
            char c = numberString.charAt(i);
            if(Character.isDigit(c)){
                cont++;
            }
        }
        if(cont >= 0){
            System.out.println("The number has " + cont + " digit");
        }else{
            System.out.println("The number has " + cont + " digits");
        }
        */

        /* 
        int cont = 0;
        String numberString = number + "";
        //Integer.toString(number);
        for(int i = 0; i < numberString.length(); i++){
            char c = numberString.charAt(i);
            if(Character.isDigit(c)){
                cont++;
            }
        }
        if(cont == 1){
            System.out.println("The number has " + cont + " digit");
        }else{
            System.out.println("The number has " + cont + " digits");
        }
        */
       int nDigits = 0;

        if(number == 0){
          nDigits = 1;
        }else{
            int n = number;
            while (n!=0) {
                nDigits++;
                n = n/10;
            }
        }
        //if(nDigits <= 0){
        if(nDigits == 1){
            System.out.println("The number has " + nDigits + " digit");
        }else{
            System.out.println("The number has " + nDigits + " digits");
        }
    }

    public static void checkPrime(int number) {// int number --> parametre
        //String listNum = number + "";
        boolean esPrimer = true;
        
        if (number < 2) {
            esPrimer = false;
        } else {
            int max = (int) Math.sqrt(number);
            for (int i = 2; i <= max; i++) {
                if (number % i == 0) {
                    esPrimer = false;
                    break;
                }
            }
        }
        if (esPrimer) {
            System.out.println("The number is a Prime number");
        } else {
            System.out.println("The number is not a Prime number");
        }

        /*
        for(int i = 0; i < listNum.length(); i++){
            char c = listNum.charAt(i);

        }
        */
       /*
        for(int i = 2; i <= Math.sqrt(number); i++){
            if(number % i == 0){
                //primer  = false;
            }
        }
        */
        /*
        if(primer){
            System.out.println("The number is a Prime number");
        }else{
            System.out.println("The number is not a Prime number"); 
        }
        */

    }

    public static void printEndMessage() {
        System.out.println("END OF PROGRAM");
    }

}