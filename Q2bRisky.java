// This is the snippet from Question 2(b), made runnable.
public class Q2bRisky {

    static int risky(int x) {
        try {
            if (x == 0) throw new ArithmeticException();
            return 10 / x;
        } catch (ArithmeticException e) {
            System.out.println("caught");
            return -1;
        } finally {
            System.out.println("done");
        }
    }

    public static void main(String[] args) {
        System.out.println("risky(0) returned: " + risky(0));
        System.out.println("-----");
        System.out.println("risky(2) returned: " + risky(2));
    }
}
