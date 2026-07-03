// A small class that uses the custom exception.
public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    // 'throws' tells the caller this method might throw the exception
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Not enough money. Balance is " + balance
                + " but you tried to withdraw " + amount);
        }
        balance = balance - amount;
        System.out.println("Withdraw ok. New balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }
}
