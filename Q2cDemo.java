// Shows the custom exception being thrown and caught.
public class Q2cDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500);
        try {
            account.withdraw(200);    // this is fine
            account.withdraw(1000);   // too much, throws the exception
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
