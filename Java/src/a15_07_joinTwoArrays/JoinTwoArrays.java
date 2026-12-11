package a15_07_joinTwoArrays;

public class JoinTwoArrays {

    public static void main(String[] args) {
        double[] array1 = {10.5, 7.4, 20.10, 35.32, 60.67, 9.21, 3.4, 53.6, 17.3, 87.8};
        double[] array2 = {12.6, 4.7, 1.31, 32.54, 60.4, 9.31, 134.0, 55.2, 12.2, 43.6, 3.6};

        double[] joined = join(array1, array2);

        System.out.print("[");
        for (int i = 0; i < joined.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(joined[i]);
        }
        System.out.println("]");
    }
    
    
    public static double[] join(double[] a, double[] b) {
        double[] result = new double[a.length + b.length];

        for (int i = 0; i < a.length; i++) {
            result[i] = a[i];
        }

        for (int i = 0; i < b.length; i++) {
            result[a.length + i] = b[i];
        }

        return result;
    }
}
