import java.util.Scanner;

public class challenge_5_4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean quitGame = false;

        while (!quitGame) {
            printHeader();
            System.out.println("1. Travel the trail");
            System.out.println("2. Learn about the trail");
            System.out.println("3. See the Oregon Top Ten");
            System.out.println("4. Turn sound off");
            System.out.println("5. End game");
            System.out.print("\nWhat is your choice? ");

            String input = scanner.nextLine().trim().toUpperCase();

            switch (input) {
                case "1", "2", "3", "4" -> openSubMenu(input, scanner);
                case "5" -> quitGame = true;
                default -> {
                    // Ignore any other symbols or invalid numbers
                }
            }
        }

        System.out.println("Happy trails!");
        scanner.close();
    }

    private static void printHeader() {
        System.out.println("\n========================================");
        System.out.println("         THE OREGON TRAIL");
        System.out.println("========================================\n");
    }

    private static void openSubMenu(String choice, Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            printHeader();
            
            String content = switch (choice) {
                case "1" -> "You are at the start of your journey in Independence, Missouri.\n" +
                            "You must reach Oregon before the winter snows block the passes.";
                case "2" -> "The Oregon Trail was a 2,170-mile historic east-west wagon route.\n" +
                            "It connected the Missouri River to valleys in Oregon.";
                case "3" -> "OREGON TOP TEN\n" +
                            "1. Stephen Cook - 7500\n" +
                            "2. Morpheus - 5400\n" +
                            "3. Neo - 3200";
                case "4" -> "Sound settings have been updated.\n" +
                            "Current status: SILENT.";
                default -> "";
            };

            System.out.println(content);
            System.out.println("\n[Press Q to return to the main menu]");

            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Q")) {
                backToMain = true;
            }
        }
    }
}