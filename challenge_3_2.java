public class challenge_3_2 {
    public static void main(String[] args) {
        char myChar = 'C';

        switch (myChar) {
            case 'A':
                System.out.println("A is Alfa");
                break;
            case 'B':
                System.out.println("B is Bravo");
                break;
            case 'C':
                System.out.println("C is Charlie");
                break;
            case 'D':
                System.out.println("D is Delta");
                break;
            case 'E':
                System.out.println("E is Echo");
                break;
            default:
                System.out.println("Letter " + myChar + " was not found");
                break;
        }
    }
}