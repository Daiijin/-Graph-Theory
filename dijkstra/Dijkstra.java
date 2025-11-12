package dijkstra;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Arrays;

/**
 * Lớp chứa logic thuật toán Dijkstra.
 */
public class Dijkstra {

    /**
     * Tính toán khoảng cách ngắn nhất từ một đỉnh nguồn (src)
     * đến tất cả các đỉnh khác trong đồ thị.
     * * @param graph Danh sách kề của đồ thị
     * @param src   Đỉnh nguồn
     */
    public static void dijkstra(List<List<Edge>> graph, int src) {
        int V = graph.size();
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(src, 0));

        while (!pq.isEmpty()) {
            Node node = pq.poll();
            int u = node.vertex;

            if (visited[u]) continue;
            visited[u] = true;

            for (Edge e : graph.get(u)) {
                int v = e.to;
                int w = e.weight;
                
                // Kiểm tra tràn số nguyên trước khi cộng
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }

        System.out.println("Khoảng cách ngắn nhất từ đỉnh " + src + ":");
        for (int i = 0; i < V; i++) {
            System.out.println("Đến " + i + " = " + (dist[i] == Integer.MAX_VALUE ? "∞" : dist[i]));
        }
    }
}