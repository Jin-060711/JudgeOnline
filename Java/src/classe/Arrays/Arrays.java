package classe.Arrays;

import java.util.Scanner;

public class Arrays {
    // Aquest metode fa: donat un numero i un enter retorna la posicio que ocupa el vector 
    // -1 si no hi hes
    /*
    public static  indexOf(int num,int[] nums2){
        for(int i= 0; i < nums2.length; i++){
            if(nums2[i] == num){
                return  i;
            }
        }
        return -1;
    }
    */
    public static void main(String[] args) {
        int num1 = 3;
        int num2 = 4;
        int num3 = 5;

        // Declarar un vector(compost)
        //int[]  --> vector int
        //char[] --> vector character
        int[] nums = {3,4,5}; // declarar la variable
        System.out.println(nums[0]);
        System.out.println(nums[2]);
        // System.out.println(nums[3]); --> ERROR ya que no existeix
        // Per modificar un element
        nums[0] = 10;
        System.out.println(nums[0]);
        // Demanar cuants element hi ha
        System.out.println("Length? " + nums.length);

        // Suma els elements de l'array
        int suma = 0;
        for(int i = 0; i < nums.length; i++){
            suma += nums[i];
        }
        System.out.println("La suma total es: " + suma);


        String[] cadenas;
        // reservar espai
        cadenas = new String[3];
        // no funciona --> cadenas = {"Hola"}

        int[] nums2 = new int[1000]; // Declaració explicita de 1000 elements
        System.out.println(nums2[50]); //Java inicializta tot els valors amb 0

        for(int i = 0; i < nums2.length; i++){
            nums2[i] = i*i;
        }
        System.out.println("pos 100: 10000 -> " + nums2[100]);

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        //System.out.printf("Index de %d al vector %d",100,indexOf(num,nums2));

        // declaracio de cadenas
        cadenas = new String[3];
        //cadenas = {"ja", "ve", "nadal"};

        for (int i = 0; i < cadenas.length; i++) {
            String cadena = cadenas[i];

        }
        String[] noms = new String[30];
        System.out.println(noms[3]);

        noms[0] = "Marina";
        if(noms[0].equalsIgnoreCase("Marina")){ //no funciona ya que error de pointer
            System.out.println(noms[0]);
        }

        noms[1] = "Pere";
        noms[3] = "Yunus";
        if(noms[2] == null){
            System.out.println(noms[2]);
        }
    }
}
