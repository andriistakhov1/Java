import java.time.LocalDate;

public class challenge_3_5 {

    public static void main(String[] args) {
        System.out.println("Input (21, 3): " + getZodiacSign(21, 3));
        System.out.println("Input (LocalDate): " + getZodiacSign(LocalDate.of(2024, 5, 20)));
        System.out.println("Input (String '15.10'): " + getZodiacSign("15.10"));
    }

    public static String getZodiacSign(int day, int month) {
        return switch (month) {
            case 1 -> (day <= 19) ? "Capricorn" : "Aquarius";
            case 2 -> (day <= 18) ? "Aquarius" : "Pisces";
            case 3 -> (day <= 20) ? "Pisces" : "Aries";
            case 4 -> (day <= 19) ? "Aries" : "Taurus";
            case 5 -> (day <= 20) ? "Taurus" : "Gemini";
            case 6 -> (day <= 20) ? "Gemini" : "Cancer";
            case 7 -> (day <= 22) ? "Cancer" : "Leo";
            case 8 -> (day <= 22) ? "Leo" : "Virgo";
            case 9 -> (day <= 22) ? "Virgo" : "Libra";
            case 10 -> (day <= 22) ? "Libra" : "Scorpio";
            case 11 -> (day <= 21) ? "Scorpio" : "Sagittarius";
            case 12 -> (day <= 21) ? "Sagittarius" : "Capricorn";
            default -> "Invalid month";
        };
    }

    public static String getZodiacSign(LocalDate date) {
        return (date == null) ? "Invalid date" : getZodiacSign(date.getDayOfMonth(), date.getMonthValue());
    }

    public static String getZodiacSign(String dateStr) {
        try {
            String[] parts = dateStr.split("\\.");
            return getZodiacSign(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        } catch (Exception e) {
            return "Invalid date format. Please use 'DD.MM'";
        }
    }
}
