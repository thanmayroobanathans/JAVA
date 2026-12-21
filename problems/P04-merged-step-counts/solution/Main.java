import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] day1 = new int[n];
        for (int i = 0; i < n; i++) day1[i] = sc.nextInt();
        int m = sc.nextInt();
        int[] day2 = new int[m];
        for (int i = 0; i < m; i++) day2[i] = sc.nextInt();

        int[] merged = new int[n + m];
        System.arraycopy(day1, 0, merged, 0, n);
        System.arraycopy(day2, 0, merged, n, m);

        long total = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < merged.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(merged[i]);
            total += merged[i];
        }
        System.out.println("Merged steps: " + sb);
        System.out.println("Total distance covered: " + total + " units");
    }
}
