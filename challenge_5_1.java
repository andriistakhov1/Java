import java.util.Scanner;

public class challenge_5_1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int counter = 1;
        int sum = 0;

        while (counter <= 5) {
            System.out.println("Enter number #" + counter + ":");

            String nextEntry = scanner.nextLine();
            try {
                int number = Integer.parseInt(nextEntry);
                counter++;
                sum += number;
            } catch (NumberFormatException nfe) {
                System.out.println("Invalid number");
            }
        }

        System.out.println("The sum of the 5 numbers is: " + sum);
        scanner.close();
    }
}