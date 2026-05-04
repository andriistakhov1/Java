public class challenge_2_2 {

    public static void main(String[] args) {
        printDataSize(500L);
        printDataSize(2048L);
        printDataSize(1572864L);
        printDataSize(1073741824L);
        printDataSize(1099511627776L);
    }

    public static void printDataSize(long bytes) {
        if (bytes < 0) {
            System.out.println("Invalid size");
            return;
        }
        String[] units = {"bytes", "KB", "MB", "GB", "TB"};
        int unitIndex = 0;
        double displaySize = bytes;
        while (displaySize >= 1024 && unitIndex < units.length - 1) {
            displaySize /= 1024;
            unitIndex++;
        }
        System.out.printf("%.2f %s%n", displaySize, units[unitIndex]);
    }
}
