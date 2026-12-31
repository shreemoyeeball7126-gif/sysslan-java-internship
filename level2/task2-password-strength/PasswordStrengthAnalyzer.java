import java.util.Scanner;

public class PasswordStrengthAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Password Strength Analyzer ===");
        System.out.print("Enter a password to analyze: ");
        String password = scanner.nextLine();

        boolean hasLength = password.length() >= 8;
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }

        int score = 0;
        if (hasLength) score++;
        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        String strength;
        if (!hasLength || score <= 2) strength = "Weak";
        else if (score <= 4) strength = "Moderate";
        else strength = "Strong";

        System.out.println("\nStrength: " + strength + " (" + score + "/5)");
        if (!hasLength) System.out.println("- Use at least 8 characters.");
        if (!hasUpper) System.out.println("- Add at least one uppercase letter.");
        if (!hasLower) System.out.println("- Add at least one lowercase letter.");
        if (!hasDigit) System.out.println("- Add at least one number.");
        if (!hasSpecial) System.out.println("- Add at least one special character (!@#$...).");

        scanner.close();
    }
}
