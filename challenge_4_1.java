public class challenge_4_1 {

    public static void main(String[] args) {
        int start = 10;
        int end = 50;
        System.out.println("Number of primes between " + start + " and " + end + ": " + countPrimesInRange(start, end));
    }

    public static int countPrimesInRange(int start, int end) {
        int min = Math.min(start, end);
        int max = Math.max(start, end);

        int count = 0;
        for (int i = min; i <= max; i++) {
            if (isPrime(i)) {
                count++;
            }
        }
        return count;
    }


    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;

        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}
