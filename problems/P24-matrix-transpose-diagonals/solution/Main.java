import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = sc.nextInt();

        System.out.println("Transpose:");
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; j++) {
                if (j > 0) sb.append(' ');
                sb.append(m[j][i]);
            }
            System.out.println(sb);
        }
        long main = 0, anti = 0;
        for (int i = 0; i < n; i++) {
            main += m[i][i];
            anti += m[i][n - 1 - i];
        }
        System.out.println("Main diagonal sum: " + main);
        System.out.println("Anti-diagonal sum: " + anti);
    }
}
