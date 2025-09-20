import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PasswordStrengthChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();
        String strength = checkPasswordStrength(password);
        System.out.println(strength);
        scanner.close();
    }

    public static String checkPasswordStrength(String password) {
        int length = password.length();
        boolean uppercase = false;
        boolean lowercase = false;
        boolean digit = false;
        Pattern pattern = Pattern.compile("[^a-zA-Z0-9]");
        Matcher matcher = pattern.matcher(password);
        boolean specialChar = matcher.find();

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                uppercase = true;
            }
            if (Character.isLowerCase(c)) {
                lowercase = true;
            }
            if (Character.isDigit(c)) {
                digit = true;
            }
        }

        if (length < 8) {
            return "Weak: Password should be at least 8 characters long.";
        } else if (!uppercase || !lowercase) {
            return "Weak: Password should contain both uppercase and lowercase characters.";
        } else if (!digit) {
            return "Weak: Password should contain at least one digit.";
        } else if (!specialChar) {
            return "Weak: Password should contain at least one special character.";
        } else {
            return "Strong: Password meets all criteria for strength.";
        }
    }
}