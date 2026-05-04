public class challenge_1_3 {

    public static void main(String[] args) {
        String testId = "37605030299"; // Example valid ID

        if (isValidEstonianId(testId)) {
            System.out.println(testId + " is a valid Estonian ID.");
        } else {
            System.out.println(testId + " is an invalid Estonian ID.");
        }
    }

    public static boolean isValidEstonianId(String id) {
        if (id == null || id.length() != 11 || !id.matches("\\d+")) {
            return false;
        }

        int[] digits = new int[11];
        for (int i = 0; i < 11; i++) {
            digits[i] = Character.getNumericValue(id.charAt(i));
        }

        int checksum = calculateChecksum(digits, new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 1});

        if (checksum == 10) {
            checksum = calculateChecksum(digits, new int[]{3, 4, 5, 6, 7, 8, 9, 1, 2, 3});
            
            if (checksum == 10) {
                checksum = 0;
            }
        }

        return checksum == digits[10];
    }

    private static int calculateChecksum(int[] digits, int[] weights) {
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += digits[i] * weights[i];
        }
        return sum % 11;
    }
}
