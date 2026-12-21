import java.util.Scanner;

public class Main {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int d = 2; (long) d * d <= n; d++) if (n % d == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] grid = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                grid[i][j] = sc.nextInt();

        boolean found = false;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (isPrime(grid[i][j])) {
                    System.out.println("Prime " + grid[i][j] + " found at (" + i + ", " + j + ")");
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No prime numbers found");
    }
}
