package a14_23_radar;

public class Radar {

    public float speed(int distanceMeters, int durationSeconds) {
        return (distanceMeters / 1000.0f)/(durationSeconds / 3600.0f);
    }

    public float fine(int distanceMeters, int durationSeconds, int maxSpeed) {
        float velocitat = speed(distanceMeters, durationSeconds);
        float limit1 = maxSpeed + 1;

        if (velocitat <= limit1) {
            return 0;
        } else if (velocitat <= maxSpeed + 30) {
            return 100;
        } else if (velocitat <= maxSpeed + 50) {
            return 300;
        } else if (velocitat <= maxSpeed + 60) {
            return 400;
        } else if (velocitat <= maxSpeed + 70) {
            return 500;
        } else {
            return 600;
        }
    }

    public byte points(int distanceMeters, int durationSeconds, int maxSpeed) {
        float velocitat = speed(distanceMeters, durationSeconds);
        float limit1 = maxSpeed + 1;

        if (velocitat <= limit1) {
            return 0;
        } else if (velocitat <= maxSpeed + 30) {
            return 0;
        } else if (velocitat <= maxSpeed + 50) {
            return 2;
        } else if (velocitat <= maxSpeed + 60) {
            return 4;
        } else {
            return 6;
        }
    }
}
