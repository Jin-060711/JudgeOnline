package a15_01_arrayTotal;

public class ArrayTotal {
    public static void main(String[] args) {
        int[] nums = {5, 8, 12, 20, 7, 15, 32, 125, 555};

        int suma = 0;
        String array = "";
        boolean primer = true;
        for (int i = 0; i < nums.length; i++) {
            suma += nums[i];
            if(primer){
                array += nums[i];
                primer = false;
            }else{
                array += ", " + nums[i];
            }
        }
        System.out.println("Array values: " + array);
        System.out.println("Total: " + suma);
    }
}
