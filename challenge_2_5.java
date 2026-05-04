public class challenge_2_5 {

    public static void main(String[] args) {
        System.out.println("Duration for 65 seconds: " + getDurationString(65));
        System.out.println("Duration for 3600 seconds: " + getDurationString(3600));
        System.out.println("Duration for 3945 seconds: " + getDurationString(3945));
        System.out.println("Duration for 0 seconds: " + getDurationString(0));
        System.out.println("Duration for -10 seconds: " + getDurationString(-10));

        System.out.println("\n---");

        System.out.println("Duration for 65 minutes, 45 seconds: " + getDurationString(65, 45));
        System.out.println("Duration for 0 minutes, 0 seconds: " + getDurationString(0, 0));
        System.out.println("Duration for 1 minute, 5 seconds: " + getDurationString(1, 5));
        System.out.println("Duration for -5 minutes, 30 seconds: " + getDurationString(-5, 30));
        System.out.println("Duration for 10 minutes, -5 seconds: " + getDurationString(10, -5));
        System.out.println("Duration for 10 minutes, 65 seconds: " + getDurationString(10, 65));
    }

    public static String getDurationString(int seconds) {
        if (seconds < 0) {
            return "Invalid value";
        }
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        return getDurationString(minutes, remainingSeconds);
    }

    public static String getDurationString(int minutes, int seconds) {
        if (minutes < 0 || seconds < 0 || seconds >= 60) {
            return "Invalid value";
        }
        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;
        return String.format("%02dh %02dm %02ds", hours, remainingMinutes, seconds);
    }
}