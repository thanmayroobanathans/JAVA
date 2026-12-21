import java.util.*;

class Range implements Iterable<Integer> {
    private final int start, end, step;
    Range(int start, int end, int step) { this.start = start; this.end = end; this.step = step; }

    public Iterator<Integer> iterator() {
        return new RangeIterator();
    }

    private class RangeIterator implements Iterator<Integer> {
        private int cur = start;

        public boolean hasNext() {
            return step > 0 ? cur < end : cur > end;
        }

        public Integer next() {
            if (!hasNext()) throw new NoSuchElementException();
            int v = cur;
            cur += step;
            return v;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Range r = new Range(sc.nextInt(), sc.nextInt(), sc.nextInt());
        StringBuilder sb = new StringBuilder();
        for (int x : r) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(x);
        }
        System.out.println(sb.length() == 0 ? "(empty)" : sb.toString());
    }
}
