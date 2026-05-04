public class challenge_6_3 {
    private String name;
    private double creditLimit;
    private String emailAddress;

    public challenge_6_3(String name, double creditLimit, String emailAddress) {
        this.name = name;
        this.creditLimit = creditLimit;
        this.emailAddress = emailAddress;
    }

    public challenge_6_3() {
        this("Default Name", 1000.0, "default@email.com");
    }

    public challenge_6_3(String name, String emailAddress) {
        this(name, 500.0, emailAddress);
    }

    public String getName() {
        return name;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public String getEmailAddress() {
        return emailAddress;
    }
}
