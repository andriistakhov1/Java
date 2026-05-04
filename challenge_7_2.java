public class challenge_7_2 {

    public static void main(String[] args) {
        // Creating instances
        ComplexNumber one = new ComplexNumber(1.0, 1.0);
        ComplexNumber number = new ComplexNumber(2.5, -1.5);

        // Using instance methods
        System.out.println("Initial 'one': " + one.getReal() + " + " + one.getImaginary() + "i");
        one.add(1.0, 1.0);
        System.out.println("After one.add(1, 1): " + one.getReal() + " + " + one.getImaginary() + "i");

        one.subtract(number.getReal(), number.getImaginary());
        System.out.println("After subtracting 'number' from 'one': " + one.getReal() + " + " + one.getImaginary() + "i");

        // Using static methods
        ComplexNumber n1 = new ComplexNumber(5.0, 3.0);
        ComplexNumber n2 = new ComplexNumber(4.0, 2.0);
        
        ComplexNumber sum = ComplexNumber.addNumbers(n1, n2);
        ComplexNumber diff = ComplexNumber.subtractNumbers(n1, n2);

        System.out.println("\nStatic method results:");
        System.out.println("n1: " + n1.getReal() + " + " + n1.getImaginary() + "i");
        System.out.println("n2: " + n2.getReal() + " + " + n2.getImaginary() + "i");
        System.out.println("Sum (n1 + n2): " + sum.getReal() + " + " + sum.getImaginary() + "i");
        System.out.println("Difference (n1 - n2): " + diff.getReal() + " + " + diff.getImaginary() + "i");
    }
}

class ComplexNumber {
    private double real;
    private double imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    /**
     * Adds parameters to the current instance fields.
     */
    public void add(double real, double imaginary) {
        this.real += real;
        this.imaginary += imaginary;
    }

    /**
     * Subtracts parameters from the current instance fields.
     */
    public void subtract(double real, double imaginary) {
        this.real -= real;
        this.imaginary -= imaginary;
    }

    /**
     * Static method to add two complex numbers and return a new result instance.
     */
    public static ComplexNumber addNumbers(ComplexNumber n1, ComplexNumber n2) {
        return new ComplexNumber(n1.real + n2.real, n1.imaginary + n2.imaginary);
    }

    /**
     * Static method to subtract two complex numbers and return a new result instance.
     */
    public static ComplexNumber subtractNumbers(ComplexNumber n1, ComplexNumber n2) {
        return new ComplexNumber(n1.real - n2.real, n1.imaginary - n2.imaginary);
    }
}