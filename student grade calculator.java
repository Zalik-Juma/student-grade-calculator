/Program to compute discount
/*
*Name:Zalik Barasa Juma
*Reg No: J77-10594-2024
*Description: Program to calculates the students grade
*/
import java.util.Scanner;

// 1. Student Class
class Student {
    // i. Attributes
    private String name;
    private double marks;
    
    // ii. Constructor to initialize attributes
    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
    
    // iii. Method to display student details
    public void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
    }
    
    // Getter methods for accessing private attributes
    public String getName() {
        return name;
    }
    
    public double getMarks() {
        return marks;
    }
}

// 2. GradeCalculator Class
class GradeCalculator {
    public String calculateGrade(double marks) {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else {
            return "D";
        }
    }
}

// 3. MainApp Class
public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Student Grade Calculator ===");
        System.out.println();
        
        // i. Accept user input to create a Student object
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter student marks (0-100): ");
        double marks = scanner.nextDouble();
        
        // Validate marks input
        if (marks < 0 || marks > 100) {
            System.out.println("Error: Marks must be between 0 and 100!");
            scanner.close();
            return;
        }
        
        // Create Student object
        Student student = new Student(name, marks);
        
        // ii. Use GradeCalculator to compute grade
        GradeCalculator gradeCalculator = new GradeCalculator();
        String grade = gradeCalculator.calculateGrade(marks);
        
        // iii. Display student details along with calculated grade
        System.out.println("\n=== Student Report ===");
        System.out.println("----------------------");
        student.displayDetails();
        System.out.println("Grade: " + grade);
        
        // Additional information about grade criteria
        System.out.println("\nGrade Criteria:");
        System.out.println("A: 90 - 100");
        System.out.println("B: 75 - 89");
        System.out.println("C: 50 - 74");
        System.out.println("D: Below 50");
        
        scanner.close();
    }
}