public class challenge_2_3 {

    public static void main(String[] args) {
        System.out.println("Should wake up (true, 1): " + shouldWakeUp(true, 1));
        System.out.println("Should wake up (false, 2): " + shouldWakeUp(false, 2));
        System.out.println("Should wake up (true, 8): " + shouldWakeUp(true, 8));
        System.out.println("Should wake up (true, -1): " + shouldWakeUp(true, -1));
        System.out.println("Should wake up (true, 23): " + shouldWakeUp(true, 23));
        System.out.println("Should wake up (true, 22): " + shouldWakeUp(true, 22));
    }

    public static boolean shouldWakeUp(boolean barking, int hourOfDay) {
        if (hourOfDay < 0 || hourOfDay > 23) {
            return false;
        }
        return barking && (hourOfDay < 8 || hourOfDay > 22);
    }
}
