import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader(System.in);
        StringBuilder out = new StringBuilder();

        int q = in.nextInt();
        Order[] history = new Order[q + 1];

        Order[] buyHeap = new Order[q + 1];
        int bSize = 0;

        Order[] sellHeap = new Order[q + 1];
        int sSize = 0;

        for (int i = 1; i <= q; i++) {
            String type = in.next();

            if (type.equals("buy")) {
                String name = in.next();
                long qty = in.nextLong();
                long prc = in.nextLong();
                Order current = new Order(i, name, qty, prc);
                history[i] = current;

                while (sSize > 0 && current.qty > 0) {
                    Order bestSell = sellHeap[1];
                    if (bestSell.isCancelled || bestSell.qty == 0) {
                        pop(sellHeap, sSize--, false);
                        continue;
                    }
                    if (bestSell.prc > current.prc) break;

                    long tQty = current.qty < bestSell.qty ? current.qty : bestSell.qty;
                    out.append("STEP ").append(i).append(": ").append(tQty).append(" ")
                            .append(current.prc).append(" ").append(bestSell.name).append(" ")
                            .append(current.name).append("\n");

                    current.qty -= tQty;
                    bestSell.qty -= tQty;
                    if (bestSell.qty == 0) pop(sellHeap, sSize--, false);
                }
                if (current.qty > 0) push(buyHeap, ++bSize, current, true);

            } else if (type.equals("sell")) {
                String name = in.next();
                long qty = in.nextLong();
                long prc = in.nextLong();
                Order current = new Order(i, name, qty, prc);
                history[i] = current;

                while (bSize > 0 && current.qty > 0) {
                    Order bestBuy = buyHeap[1];
                    if (bestBuy.isCancelled || bestBuy.qty == 0) {
                        pop(buyHeap, bSize--, true);
                        continue;
                    }
                    if (bestBuy.prc < current.prc) break;

                    long tQty = current.qty < bestBuy.qty ? current.qty : bestBuy.qty;
                    out.append("STEP ").append(i).append(": ").append(tQty).append(" ")
                            .append(current.prc).append(" ").append(current.name).append(" ")
                            .append(bestBuy.name).append("\n");

                    current.qty -= tQty;
                    bestBuy.qty -= tQty;
                    if (bestBuy.qty == 0) pop(buyHeap, bSize--, true);
                }
                if (current.qty > 0) push(sellHeap, ++sSize, current, false);

            } else if (type.equals("cancel")) {
                int target = in.nextInt();
                if (target >= 1 && target <= q && history[target] != null) {
                    history[target].isCancelled = true;
                }
            }
        }
        System.out.print(out.toString());
    }

    static void push(Order[] h, int sz, Order node, boolean isMax) {
        h[sz] = node;
        int c = sz;
        while (c > 1) {
            int p = c / 2;
            if (swap(h[p], h[c], isMax)) {
                Order t = h[p]; h[p] = h[c]; h[c] = t;
                c = p;
            } else break;
        }
    }

    static void pop(Order[] h, int sz, boolean isMax) {
        h[1] = h[sz];
        h[sz] = null;
        int n = sz - 1;
        int c = 1;
        while (c * 2 <= n) {
            int j = c * 2;
            if (j + 1 <= n && swap(h[j], h[j + 1], isMax)) j++;
            if (swap(h[c], h[j], isMax)) {
                Order t = h[c]; h[c] = h[j]; h[j] = t;
                c = j;
            } else break;
        }
    }

    static boolean swap(Order a, Order b, boolean isMax) {
        if (isMax) {
            if (a.prc < b.prc) return true;
            if (a.prc == b.prc && a.id > b.id) return true;
        } else {
            if (a.prc > b.prc) return true;
            if (a.prc == b.prc && a.id > b.id) return true;
        }
        return false;
    }
}

class Order {
    int id; String name; long qty, prc; boolean isCancelled;
    Order(int i, String n, long q, long p) { id = i; name = n; qty = q; prc = p; }
}

class FastReader {
    private InputStream in;
    private byte[] buf = new byte[65536];
    private int p, l;
    public FastReader(InputStream i) { in = i; }
    private int r() throws IOException {
        if (p >= l) { l = in.read(buf); p = 0; if (l == -1) return -1; }
        return buf[p++];
    }
    public String next() throws IOException {
        int c = r();
        while (c >= 0 && c <= 32) c = r();
        if (c == -1) return "";
        StringBuilder sb = new StringBuilder();
        while (c > 32) { sb.append((char)c); c = r(); }
        return sb.toString();
    }
    public int nextInt() throws IOException {
        int c = r(), n = 0;
        while (c >= 0 && c <= 32) c = r();
        while (c > 32) { n = n * 10 + (c - '0'); c = r(); }
        return n;
    }
    public long nextLong() throws IOException {
        int c = r(); long n = 0;
        while (c >= 0 && c <= 32) c = r();
        while (c > 32) { n = n * 10 + (c - '0'); c = r(); }
        return n;
    }
}