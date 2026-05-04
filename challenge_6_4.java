import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class challenge_6_4 {

    public static void main(String[] args) {
        List<Film> films = new ArrayList<>();
        File file = new File("/Users/andriistakhov/Documents/University/Java/ghibli_data.txt");

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String title = fileScanner.nextLine();
                String director = fileScanner.nextLine();
                String producer = fileScanner.nextLine();
                String releaseDate = fileScanner.nextLine();
                String runningTime = fileScanner.nextLine();
                String description = fileScanner.nextLine();
                films.add(new Film(title, director, producer, releaseDate, runningTime, description));
            }
        } catch (FileNotFoundException | java.util.NoSuchElementException e) {
            System.out.println("Error loading film data: " + e.getMessage());
            return;
        }

        Scanner userInput = new Scanner(System.in);
        while (true) {
            System.out.println("\n========================================");
            System.out.println("       STUDIO GHIBLI FILM ARCHIVE");
            System.out.println("========================================");
            for (int i = 0; i < films.size(); i++) {
                System.out.println((i + 1) + ". " + films.get(i).getTitle());
            }
            System.out.println("0. Exit Application");
            System.out.print("\nSelect a film number for details: ");

            String input = userInput.nextLine();
            if (input.equals("0")) {
                break;
            }

            try {
                int choice = Integer.parseInt(input);
                if (choice > 0 && choice <= films.size()) {
                    printFilmDetails(films.get(choice - 1));
                } else {
                    System.out.println("Invalid selection.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        userInput.close();
    }

    private static void printFilmDetails(Film film) {
        System.out.println("\n--- " + film.getTitle().toUpperCase() + " ---");
        System.out.println("Director:     " + film.getDirector());
        System.out.println("Producer:     " + film.getProducer());
        System.out.println("Release Date: " + film.getReleaseDate());
        System.out.println("Running Time: " + film.getRunningTime() + " mins");
        System.out.println("Description:  " + film.getDescription());
    }
}

class Film {
    private String title;
    private String director;
    private String producer;
    private String releaseDate;
    private String runningTime;
    private String description;

    public Film(String title, String director, String producer, String releaseDate, String runningTime, String description) {
        this.title = title;
        this.director = director;
        this.producer = producer;
        this.releaseDate = releaseDate;
        this.runningTime = runningTime;
        this.description = description;
    }

    public String getTitle() { return title; }

    public String getDirector() { return director; }

    public String getProducer() { return producer; }

    public String getReleaseDate() { return releaseDate; }

    public String getRunningTime() { return runningTime; }

    public String getDescription() { return description; }
}