public class challenge_3_4 {

    public static void main(String[] args) {
        System.out.println("+372 555 1234 -> " + getCountryName("+372 555 1234"));
        System.out.println("380951234567 -> " + getCountryName(380951234567L));
        System.out.println("49123456789 -> " + getCountryName(49123456789L));
        System.out.println("+35840123456 -> " + getCountryName("+35840123456"));
    }

    public static String getCountryName(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            return "Invalid input";
        }

        String cleaned = phoneNumber.replaceAll("[^0-9]", "");

        String code = "";
        if (cleaned.length() >= 3 && (cleaned.startsWith("370") || cleaned.startsWith("371") || 
            cleaned.startsWith("372") || cleaned.startsWith("358") || cleaned.startsWith("380"))) {
            code = cleaned.substring(0, 3);
        } else if (cleaned.length() >= 2 && (cleaned.startsWith("45") || cleaned.startsWith("46") || 
                   cleaned.startsWith("47") || cleaned.startsWith("48") || cleaned.startsWith("49"))) {
            code = cleaned.substring(0, 2);
        }

        return switch (code) {
            case "370" -> "Lithuania";
            case "371" -> "Latvia";
            case "372" -> "Estonia";
            case "358" -> "Finland";
            case "380" -> "Ukraine";
            case "45" -> "Denmark";
            case "46" -> "Sweden";
            case "47" -> "Norway";
            case "48" -> "Poland";
            case "49" -> "Germany";
            default -> "Unknown Country";
        };
    }

    public static String getCountryName(Long phoneNumber) {
        if (phoneNumber == null) {
            return "Invalid input";
        }
        return getCountryName(String.valueOf(phoneNumber));
    }
}