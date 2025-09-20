import java.util.Scanner;
import java.util.Random;

public class PasswordGenerator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        System.out.print("Enter the desired length of the password: ");
        int length = scanner.nextInt();
        
        if (length <= 0) {
            System.out.println("Invalid password length. Please enter a positive integer.");
            return;
        }
        
        
        String numbers = "0123456789";
        String lowerCaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String upperCaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String specialCharacters = "!@#$%^&*()-_+=<>?";

     
        StringBuilder allChars = new StringBuilder();
        
       
        System.out.print("Include numbers? (yes/no): ");
        String includeNumbers = scanner.next().toLowerCase();
        if (includeNumbers.equals("yes")) {
            allChars.append(numbers);
        }
        
        System.out.print("Include lowercase letters? (yes/no): ");
        String includeLowerCase = scanner.next().toLowerCase();
        if (includeLowerCase.equals("yes")) {
            allChars.append(lowerCaseLetters);
        }
        
        System.out.print("Include uppercase letters? (yes/no): ");
        String includeUpperCase = scanner.next().toLowerCase();
        if (includeUpperCase.equals("yes")) {
            allChars.append(upperCaseLetters);
        }
        
        System.out.print("Include special characters? (yes/no): ");
        String includeSpecialChars = scanner.next().toLowerCase();
        if (includeSpecialChars.equals("yes")) {
            allChars.append(specialCharacters);
        }
        
        
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(allChars.length());
            password.append(allChars.charAt(randomIndex));
        }
        
        System.out.println("Generated password: " + password.toString());
        
        scanner.close();
    }
}