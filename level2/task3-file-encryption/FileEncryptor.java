import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class FileEncryptor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Encrypt a file");
        System.out.println("2. Decrypt a file");
        System.out.print("Enter your choice: ");
        String choice = sc.nextLine().trim();

        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Invalid choice");
            return;
        }

        System.out.print("Enter input file name: ");
        String inputFile = sc.nextLine().trim();

        System.out.print("Enter output file name: ");
        String outputFile = sc.nextLine().trim();

        System.out.print("Enter key (1-25): ");
        if (!sc.hasNextInt()) {
            System.out.println("Key must be a number");
            return;
        }
        int key = sc.nextInt();

        if (key < 1 || key > 25) {
            System.out.println("Key must be between 1 and 25");
            return;
        }

        // decrypting is shifting backwards
        if (choice.equals("2")) {
            key = 26 - key;
        }

        try {
            String text = Files.readString(Path.of(inputFile));
            Files.writeString(Path.of(outputFile), shift(text, key));
            System.out.println("Done! Saved to " + outputFile);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    private static String shift(String text, int key) {
        String result = "";

        for (char c : text.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                c = (char) ('A' + (c - 'A' + key) % 26);
            } else if (c >= 'a' && c <= 'z') {
                c = (char) ('a' + (c - 'a' + key) % 26);
            }
            result += c;
        }

        return result;
    }
}
