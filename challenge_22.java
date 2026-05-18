import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.UnaryOperator;

public class challenge_22 {

    public static void main(String[] args) {
        // Original array of names in mixed case
        String[] names = new String[]{
                "Arvo", "Liisa", "Janis", "Liga",
                "Jonas", "Mindaugas", "Emma", "Nils"
        };

        // List of UnaryOperator interfaces to store our transformations
        List<UnaryOperator<String>> transformations = new ArrayList<>();

        // 1. Make each name upper case (Method Reference - Instance method of an arbitrary object)
        transformations.add(String::toUpperCase);

        // 2. Add a random middle initial (Lambda)
        Random random = new Random();
        transformations.add(s -> s + " " + (char) (random.nextInt(26) + 'A') + ".");

        // 3. Add a last name, which is the reverse of the first (Lambda)
        transformations.add(s -> {
            String first = s.split(" ")[0];
            String reversed = new StringBuilder(first).reverse().toString();
            return s + " " + reversed;
        });

        // 4. Custom: Swap the notation of the middle initial (Static Method Reference)
        // Transforms "NAME X. EMAN" to "NAME .X EMAN"
        transformations.add(challenge_22::swapInitialNotation);

        // 5. Custom: Add a greeting (Instance method reference of a particular object)
        challenge_22 processor = new challenge_22();
        transformations.add(processor::addGreeting);

        // Apply each function to each name and print the results at each stage
        applyAndPrint(names, transformations);
    }

    /**
     * Applies a list of transformations to an array of strings.
     * All changes are applied to the original array.
     */
    private static void applyAndPrint(String[] names, List<UnaryOperator<String>> functions) {
        for (UnaryOperator<String> function : functions) {
            for (int i = 0; i < names.length; i++) {
                // Using the transform method introduced in Java 12
                names[i] = names[i].transform(function);
            }
            // Printing the array after each stage of transformation
            System.out.println(Arrays.toString(names));
        }
    }

    /**
     * Static method used for method reference.
     * Swaps the position of the character and the dot in a middle initial.
     */
    public static String swapInitialNotation(String s) {
        String[] parts = s.split(" ");
        if (parts.length > 1 && parts[1].length() == 2 && parts[1].endsWith(".")) {
            parts[1] = "." + parts[1].charAt(0);
        }
        return String.join(" ", parts);
    }

    /**
     * Instance method used for method reference.
     */
    public String addGreeting(String s) {
        return "What's up, " + s;
    }
}