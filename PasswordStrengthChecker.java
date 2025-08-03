import java.util.Scanner;
import java.util.regex.*;

public class PasswordStrengthChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();
        
        int strengthScore = checkPasswordStrength(password);
        displayStrengthMessage(strengthScore);
        suggestImprovements(password);
    }

    // Analyze password strength
    public static int checkPasswordStrength(String password) {
        int score = 0;

        // Length check
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;

        // Contains digit
        if (Pattern.compile("[0-9]").matcher(password).find()) score++;

        // Contains lowercase letter
        if (Pattern.compile("[a-z]").matcher(password).find()) score++;

        // Contains uppercase letter
        if (Pattern.compile("[A-Z]").matcher(password).find()) score++;

        // Contains special character
        if (Pattern.compile("[^a-zA-Z0-9]").matcher(password).find()) score++;

        return score;
    }

    // Display strength result
    public static void displayStrengthMessage(int score) {
        System.out.print("Password Strength: ");
        switch (score) {
            case 0: case 1: case 2:
                System.out.println("Very Weak");
                break;
            case 3:
                System.out.println("Weak");
                break;
            case 4:
                System.out.println("Moderate");
                break;
            case 5:
                System.out.println("Strong");
                break;
            case 6:
                System.out.println("Very Strong");
                break;
        }
    }

    // Suggest improvements
    public static void suggestImprovements(String password) {
        System.out.println("\nSuggestions to improve your password:");

        if (password.length() < 8) {
            System.out.println("- Use at least 8 characters.");
        }

        if (!Pattern.compile("[0-9]").matcher(password).find()) {
            System.out.println("- Include at least one number.");
        }

        if (!Pattern.compile("[a-z]").matcher(password).find()) {
            System.out.println("- Include at least one lowercase letter.");
        }

        if (!Pattern.compile("[A-Z]").matcher(password).find()) {
            System.out.println("- Include at least one uppercase letter.");
        }

        if (!Pattern.compile("[^a-zA-Z0-9]").matcher(password).find()) {
            System.out.println("- Include at least one special character (e.g., !, @, #, $).");
        }

        if (password.length() >= 8 &&
            Pattern.compile("[0-9]").matcher(password).find() &&
            Pattern.compile("[a-z]").matcher(password).find() &&
            Pattern.compile("[A-Z]").matcher(password).find() &&
            Pattern.compile("[^a-zA-Z0-9]").matcher(password).find()) {
            System.out.println("- Your password is strong!");
        }
    }
}
