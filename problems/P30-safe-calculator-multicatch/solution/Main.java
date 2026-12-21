import java.util.Scanner;

public class Main {
    static int eval(int a, String op, int b) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return a / b;
            case "%": return a % b;
            default: throw new UnsupportedOperationException("Unknown operator: " + op);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            String op = sc.next();
            int b = sc.nextInt();
            try {
                System.out.println(eval(a, op, b));
            } catch (ArithmeticException | UnsupportedOperationException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("---");
            }
        }
    }
}
