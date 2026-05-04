import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class challenge_7_3 {

    public static void main(String[] args) {
        System.out.println("Reading bus stops data...");
        List<BusStop> allStops = loadAllStops("/Users/andriistakhov/Documents/University/Java/stops.txt");

        if (allStops.isEmpty()) {
            System.out.println("No bus stops found. Please check the file path.");
            return;
        }

        System.out.println("Calculating distances between bus stops...");
        System.out.println("Checking if bus stops are in the same area...\n");

        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            BusStop stop1 = allStops.get(random.nextInt(allStops.size()));
            BusStop stop2 = allStops.get(random.nextInt(allStops.size()));

            double distance = BusStop.getDistance(stop1, stop2);
            boolean sameArea = BusStop.isSameArea(stop1, stop2);

            // Formatting output to match the requirement (using comma as decimal separator)
            String formattedDist = String.format("%.1f", distance).replace('.', ',');

            System.out.println("Distance between " + stop1.name() + " in " + stop1.area() + 
                               " and " + stop2.name() + " in " + stop2.area() + 
                               " is " + formattedDist + " km");
            System.out.println("Are they in the same area? " + sameArea + "\n");
        }
    }

    /**
     * Reads the stops.txt file and returns a list of all BusStop instances.
     * Note: Per instructions, this handles the file reading and data parsing.
     */
    public static List<BusStop> loadAllStops(String filePath) {
        List<BusStop> stops = new ArrayList<>();
        File file = new File(filePath);

        try (Scanner scanner = new Scanner(file)) {
            if (scanner.hasNextLine()) {
                scanner.nextLine(); // Skip CSV header
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                // Basic CSV split. GTFS usually doesn't have commas in names, 
                // but some complex parsers handle quotes. Simple split used here.
                String[] values = line.split(",");
                
                if (values.length >= 6) {
                    String id = values[0];
                    String name = values[2].replace("\"", "");
                    String area = values[3].replace("\"", "");
                    double lat = Double.parseDouble(values[4]);
                    double lon = Double.parseDouble(values[5]);

                    stops.add(new BusStop(id, name, lat, lon, area));
                }
            }
        } catch (FileNotFoundException | NumberFormatException e) {
            System.err.println("Error reading stops: " + e.getMessage());
        }
        return stops;
    }
}

/**
 * BusStop record to store stop information and provide utility methods for spatial logic.
 */
record BusStop(String id, String name, double latitude, double longitude, String area) {

    /**
     * Calculates the distance between two bus stops using the Haversine formula.
     * @return Distance in kilometers.
     */
    public static double getDistance(BusStop b1, BusStop b2) {
        final int R = 6371; // Radius of the earth in km

        double latDistance = Math.toRadians(b2.latitude() - b1.latitude());
        double lonDistance = Math.toRadians(b2.longitude() - b1.longitude());

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(b1.latitude())) * Math.cos(Math.toRadians(b2.latitude()))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

    /**
     * Checks if two bus stops belong to the same area.
     */
    public static boolean isSameArea(BusStop b1, BusStop b2) {
        if (b1.area() == null || b2.area() == null) {
            return false;
        }
        return b1.area().trim().equalsIgnoreCase(b2.area().trim());
    }
}