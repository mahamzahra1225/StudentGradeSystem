package studentgradesystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.print("Enter Student Name: ");
            String name = input.nextLine();

            System.out.print("Enter Marks (0-100): ");
            int marks = input.nextInt();

            // Exception handling for invalid marks
            if (marks < 0 || marks > 100) {
                throw new Exception("Invalid Marks! Please enter between 0 and 100.");
            }

            // Creating Student object
            Student student = new Student(name, marks);

            // Grade logic
            String grade;

            if (marks >= 80)
                grade = "A";
            else if (marks >= 70)
                grade = "B";
            else if (marks >= 60)
                grade = "C";
            else
                grade = "F";

            // Percentage calculation
            double percentage = (marks / 100.0) * 100;

            // Output
            System.out.println("\n===== Student Record =====");
            System.out.println("Name: " + student.name);
            System.out.println("Marks: " + student.marks);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

            // Pass/Fail status
            if (marks >= 50)
                System.out.println("Status: PASS");
            else
                System.out.println("Status: FAIL");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}