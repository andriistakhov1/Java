public class challenge_2_6 {

    public static void main(String[] args) {
        String message = "Hello, World! 123";

        String encryptedDefault = encrypt(message);
        System.out.println("Default (3) shift: " + encryptedDefault);

        int shiftValue = 5;
        String encryptedCustom = encrypt(message, shiftValue);
        System.out.println("Custom (" + shiftValue + ") shift: " + encryptedCustom);
    }

    public static String encrypt(String message) {
        return encrypt(message, 3);
    }

    public static String encrypt(String message, int shift) {
        StringBuilder result = new StringBuilder();

        int normalizedShift = (shift % 26 + 26) % 26;

        for (char character : message.toCharArray()) {
            if (Character.isLetter(character)) {
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                char encryptedChar = (char) (base + (character - base + normalizedShift) % 26);
                result.append(encryptedChar);
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }
}
