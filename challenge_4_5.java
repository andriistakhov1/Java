public class challenge_4_5 {

    public static void main(String[] args) {
        System.out.println("Generated Password (8): " + generatePassword(8));
        System.out.println("Generated Password (15): " + generatePassword(15));
    }

    public static String generatePassword(int length) {
        if (length < 8) {
            return "Error: Minimum length must be 8.";
        }

        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits = "0123456789";
        String special = "!@#$%^&*()-_=+[]{}|;:,.<>?/";
        String allCharacters = lower + upper + digits + special;

        char[] password = new char[length];

        password[0] = lower.charAt((int) (Math.random() * lower.length()));
        password[1] = upper.charAt((int) (Math.random() * upper.length()));
        password[2] = digits.charAt((int) (Math.random() * digits.length()));
        password[3] = special.charAt((int) (Math.random() * special.length()));

        for (int i = 4; i < length; i++) {
            password[i] = allCharacters.charAt((int) (Math.random() * allCharacters.length()));
        }


        for (int i = length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            char temp = password[i];
            password[i] = password[j];
            password[j] = temp;
        }

        return new String(password);
    }
}
