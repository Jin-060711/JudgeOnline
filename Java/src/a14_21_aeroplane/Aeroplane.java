package a14_21_aeroplane;

public class Aeroplane {
    public String flightTime(double distance, double speed){
        
        double totalHours = distance / speed;

        int hores = (int) totalHours;
        int minuts = (int) Math.round((totalHours - hores) * 60);

        //String result = String.format("Time: %d:%.2d",hores,minuts);
        String result = String.format("Time: %02d:%02d",hores,minuts);
        return result;
    }
}
