
import java.util.Scanner;

public class ArrayDouble {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] values = {
            12.5, 8.75, 15.0, 8.75, -3.59, 0, 21.25,
            12.5, 6.9, 18.5, 8.75, 39.9, -2.5, 15.9, 4.25
        };

        System.out.println("1.Find the minimum value");
        System.out.println("2.Find the maximum value");
        System.out.println("3.Count values greater than a number");
        System.out.println("4.Count values within a range");
        System.out.println("5.Count zeros, positive and negative values");
        System.out.println("6.Round all values to the nearest integer");
        System.out.println("7.Divide values by an integer");
        System.out.println("8.Find the value closest to a number");
        System.out.println("9.Create an array with values in a range");
        System.out.println("0.Quit");

        int op = sc.nextInt();

        while (op < 0 || op > 9) {
            System.out.println("Invalid option. Choose again:");
            op = sc.nextInt();
        }

        double[] array = null;

        switch (op) {

            case 1:
                System.out.println(findMin(values));
                break;

            case 2:
                System.out.println(findMax(values));
                break;

            case 3:
                System.out.println("number: ");
                double number = sc.nextDouble();

                System.out.println(countGreaterThan(values, number));
                break;

            case 4:
                System.out.println("min: ");
                double min = sc.nextDouble();

                System.out.println("max: ");
                double max = sc.nextDouble();

                System.out.println(countInRange(values, min, max));
                break;

            case 5:
                int[] signs = countBySign(values);

                System.out.print("[");
                for (int i = 0; i < signs.length; i++) {
                    System.out.print(signs[i]);
                    if (i < signs.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.print("]");
                break;

            case 6:
                int[] rounded = roundValues(values);

                System.out.print("[");
                for (int i = 0; i < rounded.length; i++) {
                    System.out.print(rounded[i]);
                    if (i < rounded.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.print("]");
                break;

            case 7:
                System.out.println("Divisor? ");
                int divisor = sc.nextInt();

                array = divideBy(values, divisor);

                if (array == null) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.print("[");
                    for (int i = 0; i < array.length; i++) {
                        System.out.print(array[i]);
                        if (i < array.length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.print("]");
                }
                break;

            case 8:
                System.out.println("number: ");
                number = sc.nextDouble();

                System.out.println(findClosestToNumber(values, number));
                break;

            case 9:
                System.out.println("min: ");
                min = sc.nextDouble();

                System.out.println("max: ");
                max = sc.nextDouble();

                array = valuesInRange(values, min, max);

                System.out.print("[");
                for (int i = 0; i < array.length; i++) {
                    System.out.print(array[i]);
                    if (i < array.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.print("]");
                break;

            case 0:
                System.out.println("Quit");
                break;

            default:
                System.out.println("ERROR");
        }

        sc.close();
    }

    public static double findMin(double[] array) {
        double petit = array[0];

        for (int i = 0; i < array.length; i++) {
            petit = Math.min(petit, array[i]);
        }

        return petit;
    }

    public static double findMax(double[] array) {
        double gran = array[0];

        for (int i = 0; i < array.length; i++) {
            gran = Math.max(gran, array[i]);
        }

        return gran;
    }

    public static int countGreaterThan(double[] array, double number) {
        int cont = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > number) {
                cont++;
            }
        }

        return cont;
    }

    public static int countInRange(double[] array, double min, double max) {

        if (min > max) {
            return 0;
        }

        int cont = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] >= min && array[i] <= max) {
                cont++;
            }
        }

        return cont;
    }

    public static int[] countBySign(double[] array) {
        int[] newArray = new int[3];

        int contZero = 0;
        int contPos = 0;
        int contNeg = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                contZero++;
            } else if (array[i] > 0) {
                contPos++;
            } else {
                contNeg++;
            }
        }

        newArray[0] = contZero;
        newArray[1] = contPos;
        newArray[2] = contNeg;

        return newArray;
    }

    public static int[] roundValues(double[] array) {
        int[] arrayRound = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            arrayRound[i] = (int) Math.round(array[i]);
        }

        return arrayRound;
    }

    public static double[] divideBy(double[] array, int divisor) {

        if (divisor == 0) {
            return null;
        }

        double[] dividit = new double[array.length];

        for (int i = 0; i < array.length; i++) {
            dividit[i] = array[i] / divisor;
        }

        return dividit;
    }

    public static double findClosestToNumber(double[] array, double number) {
        double cerca = array[0];

        for (int i = 0; i < array.length; i++) {
            if (Math.abs(array[i] - number) < Math.abs(cerca - number)) {
                cerca = array[i];
            }
        }

        return cerca;
    }

    public static double[] valuesInRange(double[] array, double min, double max) {

        if (min > max) {
            return new double[0];
        }

        int cont = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] >= min && array[i] <= max) {
                cont++;
            }
        }

        double[] maxMin = new double[cont];

        int index = 0;

        for (int j = 0; j < array.length; j++) {
            if (array[j] >= min && array[j] <= max) {
                maxMin[index] = array[j];
                index++;
            }
        }

        return maxMin;
    }
}
