import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter marks for subject 1: ");
        double sub1 = input.nextDouble();
        
        System.out.print("Enter marks for subject 2: ");
        double sub2 = input.nextDouble();
        
        System.out.print("Enter marks for subject 3: ");
        double sub3 = input.nextDouble();
        
        double total = sub1 + sub2 + sub3;
        double average = total / 3;
        
        char grade;
        
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        
        System.out.println("Grade: " + grade);
        
        input.close();
    }
}