import java.util.Scanner;

public class Main {
    static long reverse(long n) {
        long rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();
            long r = n < 0 ? -reverse(-n) : reverse(n);
            boolean pal = n >= 0 && r == n;
            System.out.println(n + " -> " + r + " " + (pal ? "palindrome" : "not palindrome"));
        }
    }
}
