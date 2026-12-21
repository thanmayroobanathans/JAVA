import java.util.Scanner;

public class Main {
    static void validateGrade(int grade) {
        if (grade < 0 || grade > 100)
            throw new IllegalArgumentException("Grade must be between 0 and 100");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String gradeText = sc.nextLine().trim();
        try {
            int grade = Integer.parseInt(gradeText);
            validateGrade(grade);
            System.out.println("Student: " + name);
            System.out.println("Grade: " + grade);
        } catch (IllegalArgumentException e) {   // also catches NumberFormatException (a subclass)
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}
