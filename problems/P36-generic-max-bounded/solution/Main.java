import java.util.*;

public class Main {
    static <T extends Comparable<T>> T max(List<T> items) {
        if (items.isEmpty()) throw new IllegalArgumentException("empty list");
        T best = items.get(0);
        for (T x : items) if (x.compareTo(best) > 0) best = x;
        return best;
    }

    static <T> void swapEnds(List<T> items) {
        if (items.size() < 2) return;
        int last = items.size() - 1;
        T tmp = items.get(0);
        items.set(0, items.get(last));
        items.set(last, tmp);
    }

    static <T> String join(List<T> items) {
        StringBuilder sb = new StringBuilder();
        for (T x : items) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(x);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> ints = new ArrayList<Integer>();
        for (String s : sc.nextLine().trim().split("\\s+")) ints.add(Integer.parseInt(s));
        List<String> words = new ArrayList<String>(Arrays.asList(sc.nextLine().trim().split("\\s+")));
        List<Double> decs = new ArrayList<Double>();
        for (String s : sc.nextLine().trim().split("\\s+")) decs.add(Double.parseDouble(s));

        System.out.println("Max integer: " + max(ints));
        System.out.println("Max word: " + max(words));
        System.out.println("Max decimal: " + max(decs));
        swapEnds(ints);
        System.out.println("Integers after swapEnds: " + join(ints));
    }
}
