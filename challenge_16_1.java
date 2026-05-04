import java.util.ArrayList;

abstract class ProductForSale {
    protected String type;
    protected double price;
    protected String description;

    public ProductForSale(String type, double price, String description) {
        this.type = type;
        this.price = price;
        this.description = description;
    }

    public double getSalesPrice(int qty) {
        return qty * price;
    }

    public void printPricedItem(int qty) {
        System.out.printf("%2d qty at $%8.2f each,  %-15s %-35s Total: $%8.2f %n",
                qty, price, type, description, getSalesPrice(qty));
    }

    public abstract void showDetails();
}

class Clothing extends ProductForSale {
    public Clothing(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    public void showDetails() {
        System.out.println("Product Type: " + type + " (Clothing)");
        System.out.printf("Description: %s. Price: $%.2f%n", description, price);
        System.out.println("Care instructions: Machine wash cold, tumble dry low.");
    }
}

class Furniture extends ProductForSale {
    public Furniture(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    public void showDetails() {
        System.out.println("Product Type: " + type + " (Furniture)");
        System.out.printf("Description: %s. Price: $%.2f%n", description, price);
        System.out.println("Warranty: 5-year limited manufacturer warranty.");
    }
}

record OrderItem(int quantity, ProductForSale product) { }

public class challenge_16_1 {
    private static ArrayList<ProductForSale> storeProducts = new ArrayList<>();

    public static void main(String[] args) {
        // Initialize Store Products
        storeProducts.add(new Clothing("T-Shirt", 19.99, "100% Organic Cotton"));
        storeProducts.add(new Clothing("Blue Jeans", 49.50, "Classic Fit Denim"));
        storeProducts.add(new Furniture("Office Chair", 120.00, "Ergonomic mesh chair"));
        storeProducts.add(new Furniture("Desk Lamp", 25.00, "LED with adjustable brightness"));

        System.out.println("Welcome to the Store!");
        displayProductCatalog();

        // Manage an order
        ArrayList<OrderItem> currentOrder = new ArrayList<>();
        
        System.out.println("\n--- Processing Order ---");
        addItemToOrder(currentOrder, 0, 3); // 3 T-Shirts
        addItemToOrder(currentOrder, 2, 1); // 1 Office Chair
        addItemToOrder(currentOrder, 3, 2); // 2 Desk Lamps

        printReceipt(currentOrder);
    }

    public static void displayProductCatalog() {
        System.out.println("\n--- Product Catalog ---");
        for (var product : storeProducts) {
            System.out.println("-".repeat(40));
            product.showDetails();
        }
        System.out.println("-".repeat(40));
    }

    public static void addItemToOrder(ArrayList<OrderItem> order, int productIndex, int qty) {
        if (productIndex >= 0 && productIndex < storeProducts.size()) {
            order.add(new OrderItem(qty, storeProducts.get(productIndex)));
        } else {
            System.out.println("Invalid product selection.");
        }
    }

    public static void printReceipt(ArrayList<OrderItem> order) {
        double grandTotal = 0;
        System.out.println("\n--- SALES RECEIPT ---");
        for (var item : order) {
            item.product().printPricedItem(item.quantity());
            grandTotal += item.product().getSalesPrice(item.quantity());
        }
        System.out.println("-".repeat(80));
        System.out.printf("GRAND TOTAL: $%48.2f%n", grandTotal);
        System.out.println("-".repeat(80));
    }
}