public class challenge_7_1 {

    public static void main(String[] args) {
        // Set the static square meter cost for all carpets
        Carpet.setSquareMeterCost(8.00); // Example: 8€ per square meter

        // Create several instances of the Carpet class
        Carpet carpet1 = new Carpet(12.0, 10.0); // 12m long, 10m wide
        Carpet carpet2 = new Carpet(5.5, 7.0);   // 5.5m long, 7m wide
        Carpet carpet3 = new Carpet(0.0, 8.0);   // Invalid width, should be 0
        Carpet carpet4 = new Carpet(9.0, -3.0);  // Invalid length, should be 0
        Carpet carpet5 = new Carpet(6.0, 6.0);

        // Print their costs
        System.out.println("Cost for carpet 1 (12x10m): " + carpet1.getTotalCost() + "€");
        System.out.println("Cost for carpet 2 (5.5x7m): " + carpet2.getTotalCost() + "€");
        System.out.println("Cost for carpet 3 (0x8m): " + carpet3.getTotalCost() + "€");
        System.out.println("Cost for carpet 4 (9x0m): " + carpet4.getTotalCost() + "€");
        System.out.println("Cost for carpet 5 (6x6m): " + carpet5.getTotalCost() + "€");

        // Demonstrate changing the square meter cost
        Carpet.setSquareMeterCost(10.50);
        System.out.println("\n--- After changing square meter cost to 10.50€ ---");
        System.out.println("Cost for carpet 1 (12x10m): " + carpet1.getTotalCost() + "€");
    }
}

class Carpet {
    private double width;
    private double length;
    private static double squareMeterCost;

    public Carpet(double width, double length) {
        this.width = (width < 0) ? 0 : width;
        this.length = (length < 0) ? 0 : length;
    }

    public double getArea() {
        return width * length;
    }

    public double getTotalCost() {
        return getArea() * squareMeterCost;
    }

    // Static method to set the square meter cost
    public static void setSquareMeterCost(double cost) {
        if (cost < 0) {
            System.err.println("Square meter cost cannot be negative. Setting to 0.");
            Carpet.squareMeterCost = 0;
        } else {
            Carpet.squareMeterCost = cost;
        }
    }
}