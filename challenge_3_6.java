public class challenge_3_6 {

    public static void main(String[] args) {
        Double amount = 100.0;
        String targetCurrency = "GBP";

        Double converted = convertEuroToCurrency(amount, targetCurrency);
        System.out.println(amount + " EUR is " + converted + " " + targetCurrency);

        Double backToEuro = convertCurrencyToEuro(converted, targetCurrency);
        System.out.println(converted + " " + targetCurrency + " is " + backToEuro + " EUR");
    }

    public static Double convertEuroToCurrency(Double amount, String currencyLabel) {
        if (amount == null || currencyLabel == null) {
            return null;
        }

        double rate = getExchangeRate(currencyLabel);
        return (rate == -1.0) ? null : amount * rate;
    }

    public static Double convertCurrencyToEuro(Double amount, String currencyLabel) {
        if (amount == null || currencyLabel == null) {
            return null;
        }

        double rate = getExchangeRate(currencyLabel);
        return (rate == -1.0) ? null : amount / rate;
    }

    private static double getExchangeRate(String label) {
        return switch (label.toUpperCase()) {
            case "GBP" -> 0.86;
            case "CHF" -> 0.97;
            case "PLN" -> 4.28;
            case "DKK" -> 7.45;
            case "SEK" -> 11.35;
            case "NOK" -> 11.50;
            case "CZK" -> 25.20;
            case "HUF" -> 390.5;
            case "BGN" -> 1.95;
            case "RON" -> 4.97;
            default -> -1.0;
        };
    }
}
