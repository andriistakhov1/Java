import java.util.*;

class Student implements Comparable<Student> {

    private static int lastId = 10_000;

    private int studentId;
    private String name;
    private String course;
    private int yearStarted;

    protected static Random random = new Random();

    private static String[] firstNames = {"Ann", "Bill", "Cathy", "John", "Tim"};
    private static String[] courses = {"C++", "Java", "Python"};

    public Student() {
        studentId = lastId++;
        int lastNameIndex = random.nextInt(65, 91);
        name = firstNames[random.nextInt(5)] + " " + (char) lastNameIndex;
        course = courses[random.nextInt(3)];
        yearStarted = random.nextInt(2018, 2023);
    }

    @Override
    public String toString() {
        return "%-15d %-15s %-15s %d".formatted(studentId, name, course, yearStarted);
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public int compareTo(Student o) {
        return Integer.compare(studentId, o.studentId);
    }

    public boolean matchFieldValue(String fieldName, String value) {

        String fName = fieldName.toUpperCase();
        return switch (fName) {
            case "NAME" -> name.equalsIgnoreCase(value);
            case "COURSE" -> course.equalsIgnoreCase(value);
            case "YEAR_STARTED" -> yearStarted == Integer.parseInt(value);
            default -> false;
        };
    }
}

class ScoredStudent extends Student {

    private double percentComplete;

    public ScoredStudent() {
        super();
        percentComplete = random.nextDouble(0, 100.001);
    }

    @Override
    public String toString() {
        return "%s %10.2f%%".formatted(super.toString(), percentComplete);
    }

    @Override
    public boolean matchFieldValue(String fieldName, String value) {

        if (fieldName.equalsIgnoreCase("PERCENT_COMPLETE")) {
            return percentComplete <= Double.parseDouble(value);
        }
        return super.matchFieldValue(fieldName, value);
    }
}

class QueryList<T extends Student> extends ArrayList<T> {

    public QueryList() {
    }

    public QueryList(List<T> items) {
        super(items);
    }

    public QueryList<T> getMatches(String field, String value) {

        QueryList<T> matches = new QueryList<>();
        for (var item : this) {
            if (item.matchFieldValue(field, value)) {
                matches.add(item);
            }
        }
        return matches;
    }
}

public class challenge_19_generics {

    public static void main(String[] args) {

        QueryList<ScoredStudent> students = new QueryList<>();
        for (int i = 0; i < 25; i++) {
            students.add(new ScoredStudent());
        }

        var matches = students.getMatches("PERCENT_COMPLETE", "50.0");
        
        System.out.println("Sorted by Student ID (Natural Order):");
        matches.sort(Comparator.naturalOrder());
        matches.forEach(System.out::println);

        System.out.println("\nSorted by Course then ID:");
        matches.sort(Comparator.comparing(Student::getCourse).thenComparing(Student::getStudentId));
        matches.forEach(System.out::println);
    }
}