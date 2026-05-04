import java.util.Scanner;

public class challenge_5_2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double min = 0;
        double max = 0;
        int loopCount = 0;

        while (true) {
            System.out.println("Enter a number, or any character to quit:");
            String nextEntry = scanner.nextLine();

            try {
                double number = Double.parseDouble(nextEntry);
                if (loopCount == 0 || number < min) {
                    min = number;
                }
                if (loopCount == 0 || number > max) {
                    max = number;
                }
                loopCount++;
            } catch (NumberFormatException nfe) {
                break;
            }
        }

        if (loopCount > 0) {
            System.out.println("The minimum number was: " + min + " and the maximum number was: " + max);
        }
        scanner.close();
    }
}