import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// The old code could leak the file if an error happened before close().
// try-with-resources opens the reader in the brackets and Java closes it
// automatically at the end, even if an exception is thrown.
public class Q2dTryWithResources {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("Could not read the file: " + e.getMessage());
        }
    }
}
