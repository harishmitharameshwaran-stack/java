import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileEncryptionDecryption {

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter 'e' for encryption or 'd' for decryption: ");
        char choice = scanner.nextLine().charAt(0);

        switch (choice) {
            case 'e':
                encryptFile(scanner);
                break;
            case 'd':
                decryptFile(scanner);
                break;
            default:
                System.out.println("Invalid choice! Please enter 'e' for encryption or 'd' for decryption.");
        }
        scanner.close();
    }

    public static void encryptFile(java.util.Scanner scanner) {
        try {
            System.out.print("Enter the file name or path to encrypt: ");
            String inputFile = scanner.nextLine();
            System.out.print("Enter the name of the encrypted file to save: ");
            String outputFile = scanner.nextLine();

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            int ch;
            while ((ch = reader.read()) != -1) {
                writer.write(ch + 1);
            }

            reader.close();
            writer.close();

            System.out.println("File encrypted successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void decryptFile(java.util.Scanner scanner) {
        try {
            System.out.print("Enter the file name or path to decrypt: ");
            String inputFile = scanner.nextLine();
            System.out.print("Enter the name of the decrypted file to save: ");
            String outputFile = scanner.nextLine();

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            int ch;
            while ((ch = reader.read()) != -1) {
                writer.write(ch - 1);
            }

            reader.close();
            writer.close();

            System.out.println("File decrypted successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}