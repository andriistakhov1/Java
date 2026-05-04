public class challenge_4_2 {

    public static void main(String[] args) {
        int number = 21;
        if (isFibonacci(number)) {
            System.out.println(number + " is a Fibonacci number.");
        } else {
            System.out.println(number + " is not a Fibonacci number.");
        }
    }

    public static boolean isFibonacci(int n) {
        long x1 = 5L * n * n + 4;
        long x2 = 5L * n * n - 4;
        return isPerfectSquare(x1) || isPerfectSquare(x2);
    }

    private static boolean isPerfectSquare(long n) {
        long s = (long) Math.sqrt(n);
        return (s * s == n);
    }
}
