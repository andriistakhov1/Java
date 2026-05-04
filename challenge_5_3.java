import java.util.Scanner;

public class challenge_5_3 {

    public static void main(String[] args) {
        inputThenPrintSumAndAverage();
    }

    public static void inputThenPrintSumAndAverage() {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int count = 0;

        while (scanner.hasNextInt()) {
            sum += scanner.nextInt();
            count++;
        }

        double average = (count == 0) ? 0 : (double) sum / count;
        System.out.println("SUM = " + sum + " AVG = " + average);
        scanner.close();
    }
}
