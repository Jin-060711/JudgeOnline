package a14_17_timeConverter;

import java.util.Scanner;

public class TimeConverter {
    public static final long HOURS_PER_DAY = 24;
    public static final long MINUTES_PER_HOUR = 60;
    public static final long SECONDS_PER_MINUTE = 60;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of days:");
        int days = sc.nextInt();

        System.out.println("Enter the number of hours:");
        int hours = sc.nextInt();

        System.out.println("Enter the number of minutes:");
        int minutes = sc.nextInt();

        System.out.println("Enter the number in seconds:");
        int seconds = sc.nextInt();

        TimeConverter conviador = new TimeConverter();
        System.out.println("sToS: " + Math.round(conviador.dToS(days)*1000/10000.0) + " seconds");
        System.out.println("hToS: " + Math.round(conviador.hToS(hours)*1000/10000.0) + " seconds");
        System.out.println("mToS: " + Math.round(conviador.mToS(minutes)*1000/10000.0) + " seconds");
        System.out.println("msToS: " + Math.round(conviador.msToS(minutes, seconds)*1000/10000.0) + " seconds");
        System.out.println("hmsToS: " + Math.round(conviador.hmsToS(hours, minutes, seconds)*1000/10000.0) + " seconds");
        System.out.println("dhmsToS: " + Math.round(conviador.dhmsToS(days, hours, minutes, seconds)*1000/10000.0) + " seconds");
    }   
    public long dToS(int days){
        return days*HOURS_PER_DAY*MINUTES_PER_HOUR*SECONDS_PER_MINUTE;
    }
    public long hToS(int hours){
        return hours*MINUTES_PER_HOUR*SECONDS_PER_MINUTE;
    }
    public long mToS(int minutes){
        return minutes*SECONDS_PER_MINUTE;
    }
    public long msToS(int minutes, int seconds){
        return mToS(minutes) + seconds;
    }
    public long hmsToS(int hours, int minutes, int seconds){
        return hToS(hours) + msToS(minutes, seconds);
    }
    public long dhmsToS(int days, int hours, int minutes, int seconds){
        return dToS(days)+hmsToS(hours, minutes, seconds);
    }
    }
