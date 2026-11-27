package a14_10_triangleUtils;

public class TriangleUtils {
    public static boolean isTriangle(double a, double b, double c){
        if(a + b > c && a + c > b && b + c > a){
            return true;
        }else{
            return false;
        }
    }
    public static String typeOfTriangle(double a, double b, double c){
        String tipus = "";
        
        if(isTriangle(a, b, c)){
            if(a == b && a == c){
                tipus = "Equilateral";
            }else if((a == b && a != c)||(a == c && a != b) ||(b == c && c !=a )){
                tipus = "Isosceles";
            }else{
                tipus = "Scalene";
            }
        }else{
            tipus = "Error";
        }
        return tipus;
    }
    public static double area(double a, double b, double c){
        if(typeOfTriangle(a, b, c).equalsIgnoreCase("Equilateral")){
            return Math.sqrt(3) * Math.pow(a, 2) / 4;
        }else if(typeOfTriangle(a, b, c).equalsIgnoreCase("Isosceles")){
            if(a == b){
                return c * Math.sqrt(Math.pow(a, 2) - Math.pow(c, 2) / 4) / 2;
            }else if(a == c){
                return b * Math.sqrt(Math.pow(a, 2) - Math.pow(b, 2) / 4) / 2;
            }else{
                return a * Math.sqrt(Math.pow(b, 2) - Math.pow(a, 2) / 4) / 2;
            }
        }else if(typeOfTriangle(a, b, c).equalsIgnoreCase("Scalene")){
            double s = perimeter(a, b, c) / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }else{
            return -1;
        }
    }
    public static double perimeter(double a, double b, double c){
        return a + b + c;
    }
    public static double angleA(double a, double b, double c){
        return Math.toDegrees(Math.acos((Math.pow(b, 2) + Math.pow(c, 2) - Math.pow(a, 2)) / (2 * b * c)));
    }
    public static double angleB(double a, double b, double c){
        return Math.toDegrees(Math.acos((Math.pow(a, 2) + Math.pow(c, 2) - Math.pow(b, 2)) / (2 * a * c)));
    }
    public static double angleC(double a, double b, double c){
        return Math.toDegrees(Math.acos((Math.pow(a, 2) + Math.pow(b, 2) - Math.pow(c, 2)) / (2 * a * b)));
    }
}