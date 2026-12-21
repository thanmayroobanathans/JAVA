import java.util.Scanner;

public class Main {
    static String grade(int marks) {
        if (marks < 0 || marks > 100) return "Invalid";
        switch (marks / 10) {
            case 10:
            case 9: return "S";
            case 8: return "A";
            case 7: return "B";
            case 6: return "C";
            case 5: return "D";
            case 4: return "E";
            default: return "F";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int m = sc.nextInt();
            System.out.println(m + ": " + grade(m));
        }
    }
}
