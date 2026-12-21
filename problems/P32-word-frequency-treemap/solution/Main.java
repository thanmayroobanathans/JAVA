import java.util.*;
import java.util.regex.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> freq = new TreeMap<String, Integer>();
        Pattern word = Pattern.compile("[a-zA-Z]+");
        while (sc.hasNextLine()) {
            Matcher m = word.matcher(sc.nextLine());
            while (m.find()) {
                String w = m.group().toLowerCase();
                Integer c = freq.get(w);
                freq.put(w, c == null ? 1 : c + 1);
            }
        }
        for (Map.Entry<String, Integer> e : freq.entrySet())
            System.out.println(e.getKey() + ": " + e.getValue());

        List<Map.Entry<String, Integer>> entries = new ArrayList<Map.Entry<String, Integer>>(freq.entrySet());
        Collections.sort(entries, new Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> a, Map.Entry<String, Integer> b) {
                int ca = a.getValue(), cb = b.getValue();
                if (ca != cb) return cb - ca;
                return a.getKey().compareTo(b.getKey());
            }
        });
        System.out.println("Top 3:");
        for (int i = 0; i < Math.min(3, entries.size()); i++)
            System.out.println((i + 1) + ". " + entries.get(i).getKey() + " (" + entries.get(i).getValue() + ")");
    }
}
