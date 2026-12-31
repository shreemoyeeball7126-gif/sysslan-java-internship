import java.util.*;

public class PasswordStrengthAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        boolean longEnough = pass.length() >= 8;
        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        boolean symbol = false;
        boolean hasSpace = false;

        for (int i = 0; i < pass.length(); i++) {
            char ch = pass.charAt(i);
            if (Character.isUpperCase(ch)) {
                upper = true;
            } else if (Character.isLowerCase(ch)) {
                lower = true;
            } else if (Character.isDigit(ch)) {
                digit = true;
            } else if (Character.isWhitespace(ch)) {
                hasSpace = true;
            } else {
                symbol = true;
            }
        }

        int points = 0;
        if (longEnough) points++;
        if (upper) points++;
        if (lower) points++;
        if (digit) points++;
        if (symbol) points++;

        System.out.println();
        if (hasSpace) {
            System.out.println("Warning: password contains spaces.");
        }

        if (!longEnough || points <= 2) {
            System.out.println("Strength: Weak (" + points + "/5)");
        } else if (points <= 4) {
            System.out.println("Strength: Medium (" + points + "/5)");
        } else {
            System.out.println("Strength: Strong (" + points + "/5)");
        }

        if (!longEnough) System.out.println("Missing: at least 8 characters");
        if (!upper) System.out.println("Missing: uppercase letter");
        if (!lower) System.out.println("Missing: lowercase letter");
        if (!digit) System.out.println("Missing: digit");
        if (!symbol) System.out.println("Missing: special symbol");

        sc.close();
    }
}
