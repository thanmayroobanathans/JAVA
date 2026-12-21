import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        if (n < 100 || n > 999) {
            System.out.println("Invalid input");
            return;
        }
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        System.out.println("Sum of digits: " + sum);
        System.out.println("The sum is " + (sum % 2 == 0 ? "even" : "odd"));
    }
}
