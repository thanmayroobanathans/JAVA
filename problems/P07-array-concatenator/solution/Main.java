import java.util.Scanner;

class ArrayConcatenator {
    private final int[] result;

    ArrayConcatenator(int[] a, int[] b) {
        result = new int[a.length + b.length];
        for (int i = 0; i < a.length; i++) result[i] = a[i];
        for (int i = 0; i < b.length; i++) result[a.length + i] = b[i];
    }

    void print() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < result.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(result[i]);
        }
        System.out.println(sb);
    }
}

public class Main {
    static int[] readArray(Scanner sc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = readArray(sc);
        int[] b = readArray(sc);
        new ArrayConcatenator(a, b).print();
    }
}
