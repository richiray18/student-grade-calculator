import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--------------------------------");
        System.out.println("  Student Grade Calculator  ");
        System.out.println("--------------------------------");

        // 1. Input: Get number of subjects
        System.out.print("Enter the total number of subjects: ");
        int numSubjects = scanner.nextInt();

        int totalMarks = 0;

        // 2. Loop to get marks for each subject
        for (int i = 1; i <= numSubjects; i++) {
            System.out.print("Enter marks obtained in Subject " + i + " (out of 100): ");
            int marks = scanner.nextInt();

            // Basic validation
            while (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Please enter a value between 0 and 100.");
                System.out.print("Enter marks obtained in Subject " + i + ": ");
                marks = scanner.nextInt();
            }
            
            totalMarks += marks;
        }

        // 3. Calculate Results
        // Use double for precise percentage calculation
        double averagePercentage = (double) totalMarks / numSubjects;
        
        // 4. Determine Grade
        String grade = calculateGrade(averagePercentage);

        // 5. Output Results
        System.out.println("\n--- Result Summary ---");
        System.out.println("Total Marks:      " + totalMarks);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade Assigned:   " + grade);
        
        scanner.close();
    }

    // Helper method to determine grade based on percentage
    private static String calculateGrade(double percentage) {
        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "F (Fail)";
        }
    }
}