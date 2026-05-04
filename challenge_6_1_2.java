public class challenge_6_1_2 {

    public static void main(String[] args) {
        challenge_6_1_1 myAccount = new challenge_6_1_1();

        myAccount.setAccountNumber("123456789");
        myAccount.setBalance(500.00);
        myAccount.setCustomerName("Andrii Stakhov");
        myAccount.setEmail("andrii@example.com");
        myAccount.setPhoneNumber("(555) 123-4567");

        System.out.println("Account for " + myAccount.getCustomerName() + " initialized.");

        myAccount.withdrawFunds(100.0);
        myAccount.depositFunds(250.0);
        myAccount.withdrawFunds(700.0); // Should fail due to insufficient funds
        myAccount.withdrawFunds(650.0); // Should succeed
    }
}
