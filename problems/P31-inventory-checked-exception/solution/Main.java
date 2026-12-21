import java.util.*;

class OutOfStockException extends Exception {
    OutOfStockException(String message) { super(message); }
}

public class Main {
    static Map<String, Integer> stock = new TreeMap<String, Integer>();

    static void remove(String item, int qty) throws OutOfStockException {
        int have = stock.containsKey(item) ? stock.get(item) : 0;
        if (have < qty)
            throw new OutOfStockException("Not enough " + item + " (have " + have + ", need " + qty + ")");
        stock.put(item, have - qty);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) stock.put(sc.next(), sc.nextInt());
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            String cmd = sc.next(), item = sc.next();
            int qty = sc.nextInt();
            if (cmd.equals("add")) {
                int now = (stock.containsKey(item) ? stock.get(item) : 0) + qty;
                stock.put(item, now);
                System.out.println("Added " + qty + " " + item + ", now " + now);
            } else {
                try {
                    remove(item, qty);
                    System.out.println("Removed " + qty + " " + item + ", now " + stock.get(item));
                } catch (OutOfStockException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
        for (Map.Entry<String, Integer> e : stock.entrySet())
            System.out.println(e.getKey() + "=" + e.getValue());
    }
}
