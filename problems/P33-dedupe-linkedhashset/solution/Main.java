import java.util.*;

public class Main {
    static String join(Collection<Integer> c) {
        StringBuilder sb = new StringBuilder();
        for (int x : c) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(x);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> ordered = new LinkedHashSet<Integer>();
        Set<Integer> dups = new TreeSet<Integer>();
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (!ordered.add(x)) dups.add(x);
        }
        System.out.println("Unique (insertion order): " + join(ordered));
        System.out.println("Unique (sorted): " + join(new TreeSet<Integer>(ordered)));
        System.out.println("Duplicates: " + (dups.isEmpty() ? "none" : join(dups)));
    }
}
