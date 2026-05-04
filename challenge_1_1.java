public class challenge_1_1 {
    public static void main(String[] args) {
        double firstValue = 20.00;
        double secondValue = 80.00;
        double totalValue = (firstValue + secondValue) * 100.00;
        double remainder = totalValue % 40.00;
        boolean isNoRemainder = (remainder == 0.00);
        System.out.println("The boolean result is: " + isNoRemainder);
        if (!isNoRemainder) {
            System.out.println("got some remainder");
        }
    }
}