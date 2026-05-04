public class challenge_9_1 {

    public static void main(String[] args) {
        String badText = "  This  is 3 . 14 test ,with many  errors - like this one! ( Is it working ? ) Or 50 -50... ";
        
        System.out.println("Original text: [" + badText + "]\n");
        
        String fixedText = spaceInvestigator(badText);
        
        System.out.println("\nFixed text: [" + fixedText + "]");
    }

    public static String spaceInvestigator(String text) {
        String result = text;
        
        result = step1_trim(result);
        result = step2_collapseSpaces(result);
        result = step3_punctuationSpacing(result);
        result = step4_fixDecimals(result);
        result = step5_fixHyphens(result);
        result = step6_fixClosingPunctuation(result);

        return result;
    }

    private static String step1_trim(String text) {
        String processed = text.trim();
        System.out.println("Step 1 Report: Leading and trailing spaces removed.");
        return processed;
    }

    private static String step2_collapseSpaces(String text) {
        String processed = text.replaceAll("\\s{2,}", " ");
        System.out.println("Step 2 Report: Multiple spaces collapsed to single spaces.");
        return processed;
    }

    private static String step3_punctuationSpacing(String text) {
        String processed = text.replaceAll("\\s+([,.!?:;])", "$1")
                               .replaceAll("([,.!?:;])(?=[^\\s,.!?:;])", "$1 ");
        System.out.println("Step 3 Report: Standardized spacing before and after punctuation marks.");
        return processed;
    }

    private static String step4_fixDecimals(String text) {
        String processed = text.replaceAll("(\\d)\\s*\\.\\s*(\\d)", "$1.$2");
        System.out.println("Step 4 Report: Spaces removed around decimal periods between numerals.");
        return processed;
    }

    private static String step5_fixHyphens(String text) {
        String processed = text.replaceAll("(\\w|\\d)\\s*([-–])\\s*(\\w|\\d)", "$1$2$3");
        System.out.println("Step 5 Report: Spaces removed around dashes and hyphens between words or numerals.");
        return processed;
    }

    private static String step6_fixClosingPunctuation(String text) {
        String processed = text.replaceAll("\\s*([!?])\\s*(?=[\\)\\]\"])", "$1");
        System.out.println("Step 6 Report: Spaces removed around question/exclamation marks followed by closing marks.");
        return processed;
    }
}