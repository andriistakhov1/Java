public class challenge_4_4 {

    public static void main(String[] args) {
        System.out.println("Is 707 a palindrome? " + isPalindrome(707));
        System.out.println("Is 1221 a palindrome? " + isPalindrome(1221));
        System.out.println("Is 11212 a palindrome? " + isPalindrome(11212));
        System.out.println("Is -121 a palindrome? " + isPalindrome(-121));
    }

    public static boolean isPalindrome(int number) {
        int reverse = 0;
        int originalNumber = number;
        
        while (number != 0) {
            int lastDigit = number % 10;
            reverse = (reverse * 10) + lastDigit;
            number /= 10;
        }

        return originalNumber == reverse;
    }
}
