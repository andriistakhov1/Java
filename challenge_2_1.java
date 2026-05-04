public class challenge_2_1 {

    public static void main(String[] args) {
        int score = 85;
        System.out.println("Score: " + score + " = Grade: " + getGrade(score));
    }

    public static String getGrade(int score) {
        if (score < 0 || score > 100) {
            return "Invalid Score";
        } else if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else if (score >= 50) {
            return "E";
        } else {
            return "F";
        }
    }
}