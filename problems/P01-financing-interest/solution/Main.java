import java.util.Scanner;

public class Main {
    static double interest(double principal, double rate) {
        return principal * rate / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double p1 = sc.nextDouble(), r1 = sc.nextDouble();
        double p2 = sc.nextDouble(), r2 = sc.nextDouble();
        System.out.printf("Interest for Option 1: %.2f%n", interest(p1, r1));
        System.out.printf("Interest for Option 2: %.2f%n", interest(p2, r2));
    }
}
