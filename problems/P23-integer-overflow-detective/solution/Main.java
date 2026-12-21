import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        int asInt = a * b;
        long asLong = (long) a * b;
        System.out.println("int product: " + asInt);
        System.out.println("long product: " + asLong);
        System.out.println("Overflow: " + (asInt != asLong ? "yes" : "no"));
    }
}
