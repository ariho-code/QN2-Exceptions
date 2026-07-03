// A custom CHECKED exception.
// It extends Exception (not RuntimeException), so the compiler
// forces the caller to either catch it or declare it.
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
