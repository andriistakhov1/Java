import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class challenge_15 {

    record Place(String name, int distance) {
        @Override
        public String toString() {
            return String.format("%s (%d km)", name, distance);
        }
    }

    public static void main(String[] args) {
        LinkedList<Place> itinerary = new LinkedList<>();

        addPlace(itinerary, new Place("Tallinn", 0));
        addPlace(itinerary, new Place("Pärnu", 127));
        addPlace(itinerary, new Place("Tartu", 179));
        addPlace(itinerary, new Place("Viljandi", 147));
        addPlace(itinerary, new Place("Võru", 246));
        addPlace(itinerary, new Place("Põlva", 224));

        var scanner = new Scanner(System.in);
        var iterator = itinerary.listIterator();
        boolean quit = false;
        boolean movingForward = true;

        printMenu();
        System.out.println("Starting journey at: " + itinerary.getFirst());
        if (iterator.hasNext()) iterator.next();

        while (!quit) {
            System.out.print("\nEnter action (F, B, L, M, Q): ");
            String input = scanner.nextLine().trim().toUpperCase();
            String action = input.isEmpty() ? " " : input.substring(0, 1);

            switch (action) {
                case "F" -> {
                    if (!movingForward) {
                        movingForward = true;
                        if (iterator.hasNext()) iterator.next();
                    }
                    if (iterator.hasNext()) {
                        System.out.println("Moving forward to: " + iterator.next());
                    } else {
                        System.out.println("Reached the end of the itinerary.");
                    }
                }
                case "B" -> {
                    if (movingForward) {
                        movingForward = false;
                        if (iterator.hasPrevious()) iterator.previous();
                    }
                    if (iterator.hasPrevious()) {
                        System.out.println("Moving backward to: " + iterator.previous());
                    } else {
                        System.out.println("Back at the starting point.");
                    }
                }
                case "L" -> System.out.println("Full Itinerary: " + itinerary);
                case "M" -> printMenu();
                case "Q" -> quit = true;
                default -> System.out.println("Invalid action.");
            }
        }
    }

    private static void addPlace(LinkedList<Place> list, Place place) {
        ListIterator<Place> iterator = list.listIterator();
        while (iterator.hasNext()) {
            Place current = iterator.next();
            if (current.name().equalsIgnoreCase(place.name())) {
                System.out.println("Duplicate town ignored: " + place.name());
                return;
            }
            if (place.distance() < current.distance()) {
                iterator.previous();
                iterator.add(place);
                return;
            }
        }
        iterator.add(place);
    }

    private static void printMenu() {
        System.out.println("""
                Available actions:
                (F)orward - Move to next town
                (B)ackward - Move to previous town
                (L)ist - Show full itinerary
                (M)enu - Show available actions
                (Q)uit - Exit program""");
    }
}