import java.util.*;

public class Main {
    static char[] key(String s) {
        char[] c = s.replace(" ", "").toLowerCase().toCharArray();
        Arrays.sort(c);
        return c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] p = sc.nextLine().split("\\|", -1);
            String a = p[0].trim(), b = p[1].trim();
            boolean ana = Arrays.equals(key(a), key(b));
            System.out.println(a + " | " + b + " -> " + (ana ? "anagram" : "not anagram"));
        }
        String built = new String("java");
        System.out.println("new String(\"java\") == \"java\": " + (built == "java") + ", equals: " + built.equals("java"));
    }
}
