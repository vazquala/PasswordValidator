import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;
        boolean isValid = false; // What is the point of this boolean?

        System.out.println("=== PASSWORD VALIDATOR ===");
        System.out.println("Password Requirements:");
        System.out.println("- At least 8 characters long");
        System.out.println("- At least one uppercase letter");
        System.out.println("- At least one lowercase letter");
        System.out.println("- At least one digit (0-9)");
        System.out.println();

        boolean hasMinLength;
        boolean hasUpperCase;
        boolean hasLowercase;
        boolean hasDigit;

        do {
            System.out.print("Enter a password: ");
            password = scanner.nextLine();
            hasMinLength = hasMinimumLength(password);
            if (hasMinLength) {
                System.out.println("Password length minimum not met.");
            }
            hasUpperCase = hasUppercase(password);
            if (hasUpperCase) {
                System.out.println("Password uppercase condition not met.");
            }
            hasLowercase = hasLowercase(password);
            if (hasLowercase) {
                System.out.println("Password lowercase condition not met.");
            }
            hasDigit = hasDigit(password);
            if (hasDigit) {
                System.out.println("Password digit condition not met.");
            }

        }while(!hasMinLength || !hasUpperCase || !hasLowercase || !hasDigit);

        System.out.println("Your password is valid");

        scanner.close();
    }

    public static boolean hasMinimumLength(String password) {
        return password.length() >= 8;
    }

    public static boolean hasUppercase(String password) {
        int i = 0;
        while (i < password.length()) {
            if (Character.isUpperCase(password.charAt(i))) {
                return true;
            }
            i++;
        }
        return false;
    }

    public static boolean hasLowercase(String password) {
        int i = 0;
        while (i < password.length()) {
            if (Character.isLowerCase(password.charAt(i))) {
                return true;
            }
            i++;
        }
        return false;
    }

    public static boolean hasDigit(String password) {
        int i = 0;
        while (i < password.length()) {
            if (Character.isDigit(password.charAt(i))) {
                return true;
            }
            i++;
        }
        return false;
    }
}