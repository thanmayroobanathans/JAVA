import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Queue<String> q = new LinkedList<String>();
        for (int i = 0; i < n; i++) {
            String[] p = sc.nextLine().trim().split("\\s+", 2);
            if (p[0].equals("JOIN")) {
                q.offer(p[1]);
                System.out.println(p[1] + " joined (queue size " + q.size() + ")");
            } else if (p[0].equals("SERVE")) {
                String s = q.poll();
                System.out.println(s == null ? "No one to serve" : "Served " + s);
            } else {
                String s = q.peek();
                System.out.println(s == null ? "Queue is empty" : "Next: " + s);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (String s : q) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(s);
        }
        System.out.println("Remaining: " + (sb.length() == 0 ? "none" : sb.toString()));
    }
}
