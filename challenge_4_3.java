public class challenge_4_3 {

    public static void main(String[] args) {
        System.out.println("Sum of digits in 125 is " + sumDigits(125));
        System.out.println("Sum of digits in -125 is " + sumDigits(-125));
        System.out.println("Sum of digits in 4 is " + sumDigits(4));
        System.out.println("Sum of digits in 32123 is " + sumDigits(32123));
    }

    public static int sumDigits(int number) {
        if (number < 0) {
            return -1;
        }

        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }

        return sum;
    }
}
