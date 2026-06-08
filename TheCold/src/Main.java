import java.util.*;

public class Main {

    static class Edge {
        int to;
        int weight;
        int type;

        public Edge(int to, int weight, int type) {
            this.to = to;
            this.weight = weight;
            this.type = type;
        }
    }

    static class Node implements Comparable<Node> {
        int id;
        long dist;

        public Node(int id, long dist) {
            this.id = id;
            this.dist = dist;
        }

        @Override
        public int compareTo(Node other) {
            return Long.compare(this.dist, other.dist);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int k = scanner.nextInt();

        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            int w = scanner.nextInt();
            int t = scanner.nextInt();

            adj.get(u).add(new Edge(v, w, t));
            adj.get(v).add(new Edge(u, w, t));
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, -1);

        PriorityQueue<Node> pq = new PriorityQueue<>();

        dist[1] = 0;
        pq.add(new Node(1, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.id;
            long d = current.dist;

            if (d > dist[u] && dist[u] != -1) continue;
            if (u == n) break;

            for (Edge e : adj.get(u)) {
                long newDist = d + e.weight;
                boolean canGo = false;

                if (e.type == 1) {
                    canGo = true;
                } else {
                    if (newDist <= k) {
                        canGo = true;
                    }
                }

                if (canGo) {
                    if (dist[e.to] == -1 || newDist < dist[e.to]) {
                        dist[e.to] = newDist;
                        pq.add(new Node(e.to, newDist));
                    }
                }
            }
        }

        System.out.println(dist[n]);
    }
}