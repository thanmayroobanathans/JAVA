import java.util.*;

public class Main {
    static double median(List<Double> xs) {
        List<Double> s = new ArrayList<Double>(xs);
        Collections.sort(s);
        int n = s.size();
        return n % 2 == 1 ? s.get(n / 2) : (s.get(n / 2 - 1) + s.get(n / 2)) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, List<Double>> temps = new HashMap<String, List<Double>>();
        List<Double> all = new ArrayList<Double>();
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            List<Double> list = temps.get(parts[0]);
            if (list == null) {
                list = new ArrayList<Double>();
                temps.put(parts[0], list);
            }
            for (int j = 1; j < parts.length; j++) {
                double t = Double.parseDouble(parts[j]);
                list.add(t);
                all.add(t);
            }
        }
        List<String> cities = new ArrayList<String>(temps.keySet());
        Collections.sort(cities);
        for (String c : cities) System.out.printf("%s: %.2f%n", c, median(temps.get(c)));
        System.out.printf("Overall median: %.2f%n", median(all));
    }
}
