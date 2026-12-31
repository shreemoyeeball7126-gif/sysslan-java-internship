import java.security.SecureRandom;
import java.util.Scanner;

public class PasswordGenerator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SecureRandom random = new SecureRandom();

        System.out.print("Enter password length (at least 8): ");
        int length = sc.nextInt();

        if (length < 8) {
            System.out.println("Length must be at least 8");
            return;
        }

        String pool = "";

        System.out.print("Include uppercase? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {
            pool += "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        }

        System.out.print("Include lowercase? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {
            pool += "abcdefghijklmnopqrstuvwxyz";
        }

        System.out.print("Include digits? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {
            pool += "0123456789";
        }

        System.out.print("Include symbols? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {
            pool += "!@#$%^&*";
        }

        if (pool.isEmpty()) {
            System.out.println("Select at least one type");
            return;
        }

        String password = "";

        for (int i = 0; i < length; i++) {
            int position = random.nextInt(pool.length());
            password += pool.charAt(position);
        }

        System.out.println("Your password: " + password);
    }
}
