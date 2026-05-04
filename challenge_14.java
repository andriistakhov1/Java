import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class challenge_14 {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean quit = false;
        ArrayList<String> groceryList = new ArrayList<>();

        while (!quit) {
            System.out.println("\nAvailable actions:");
            System.out.println("0 - to shutdown");
            System.out.println("1 - to add item(s) to list (comma delimited list)");
            System.out.println("2 - to remove any items (comma delimited list)");
            System.out.print("Enter a number for which action you want to do: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addItems(groceryList);
                case "2" -> removeItems(groceryList);
                case "0" -> quit = true;
                default -> System.out.println("Invalid choice. Please enter 0, 1, or 2.");
            }
            
            if (!quit) {
                printSortedList(groceryList);
            }
        }
        System.out.println("Application shut down.");
    }

    private static void addItems(ArrayList<String> list) {
        System.out.print("Add item(s) [separate items by comma]: ");
        String[] items = scanner.nextLine().split(",");

        for (String i : items) {
            String trimmed = i.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            if (list.contains(trimmed)) {
                System.out.println("Item '" + trimmed + "' is already in the list.");
            } else {
                list.add(trimmed);
            }
        }
    }

    private static void removeItems(ArrayList<String> list) {
        System.out.print("Remove item(s) [separate items by comma]: ");
        String[] items = scanner.nextLine().split(",");

        for (String i : items) {
            String trimmed = i.trim();
            if (list.contains(trimmed)) {
                list.remove(trimmed);
            } else {
                System.out.println("Item '" + trimmed + "' not found in list.");
            }
        }
    }

    private static void printSortedList(ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("\nYour grocery list is currently empty.");
            return;
        }

        list.sort(Comparator.naturalOrder());
        System.out.println("\n--- Current Grocery List ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%d. %s%n", (i + 1), list.get(i));
        }
        System.out.println("----------------------------");
    }
}