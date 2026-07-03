// This is the snippet from Question 2(a), made runnable so we can see the output.
public class Q2aMystery {

    static int mystery() {
        try {
            System.out.println("A");
            return 1;
        } catch (Exception e) {
            System.out.println("B");
            return 2;
        } finally {
            System.out.println("C");
            return 3;   // a return inside finally replaces the earlier return
        }
    }

    public static void main(String[] args) {
        System.out.println(mystery());
    }
}
