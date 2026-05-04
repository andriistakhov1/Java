public class challenge_3_1 {

    public static void main(String[] args) {
        System.out.println("A: " + getNatoWord('A'));
        System.out.println("a: " + getNatoWord('a'));
        System.out.println("C: " + getNatoWord('C'));
        System.out.println("R: " + getNatoWord('R'));
        System.out.println("Z: " + getNatoWord('Z'));
        System.out.println("5: " + getNatoWord('5'));
        System.out.println("?: " + getNatoWord('?'));
    }

    public static String getNatoWord(char character) {
        char upperChar = Character.toUpperCase(character);

        switch (upperChar) {
            case 'A': return "Alfa";
            case 'B': return "Bravo";
            case 'C': return "Charlie";
            case 'D': return "Delta";
            case 'E': return "Echo";
            case 'F': return "Foxtrot";
            case 'G': return "Golf";
            case 'H': return "Hotel";
            case 'I': return "India";
            case 'J': return "Juliett";
            case 'K': return "Kilo";
            case 'L': return "Lima";
            case 'M': return "Mike";
            case 'N': return "November";
            case 'O': return "Oscar";
            case 'P': return "Papa";
            case 'Q': return "Quebec";
            case 'R': return "Romeo";
            case 'S': return "Sierra";
            case 'T': return "Tango";
            case 'U': return "Uniform";
            case 'V': return "Victor";
            case 'W': return "Whiskey";
            case 'X': return "X-ray";
            case 'Y': return "Yankee";
            case 'Z': return "Zulu";
            default: return "Not a letter";
        }
    }
}
