import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of grades: ");
        int numGrades = scanner.nextInt();
        
        if (numGrades <= 0) {
            System.out.println("Invalid number of grades. Please enter a positive integer.");
            return;
        }
        
        int[] grades = new int[numGrades];
        
        
        for (int i = 0; i < numGrades; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = scanner.nextInt();
        }
        
      
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        double average = sum / numGrades;
        
        System.out.println("Average grade: " + average);
        
        scanner.close();
    }
}