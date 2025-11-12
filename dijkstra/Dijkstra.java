package dijkstra;  

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Arrays;

public class Dijkstra {

    /**
     * Thuật toán Dijkstra để tìm khoảng cách ngắn nhất từ đỉnh nguồn đến tất cả các đỉnh khác.
     * @param graph Đồ thị (danh sách kề)
     * @param src   Đỉnh nguồn
     */
    public static void dijkstra(List<List<Edge>> graph, int src) {
        int V = graph.size(); // Số đỉnh
        
        // Mảng khoảng cách (d[v])
        int[] dist = new int[V];
        
        // Mảng cha để theo dõi đường đi (truy vết)
        int[] parent = new int[V]; 
        
        boolean[] visited = new boolean[V]; // Đánh dấu đỉnh đã được xử lý
        
        Arrays.fill(dist, Integer.MAX_VALUE); // Khởi tạo khoảng cách ban đầu là vô hạn
        Arrays.fill(parent, -1); // -1 biểu thị không có cha
        
        dist[src] = 0; // Khoảng cách từ đỉnh nguồn đến chính nó là 0
        parent[src] = -1; // Đỉnh nguồn không có cha

        PriorityQueue<Node> pq = new PriorityQueue<>(); // Hàng đợi ưu tiên để chọn đỉnh có khoảng cách nhỏ nhất
        pq.add(new Node(src, 0)); // Thêm đỉnh nguồn vào hàng đợi

        // Vòng lặp chính của thuật toán Dijkstra
        while (!pq.isEmpty()) { 
            Node node = pq.poll(); // Lấy đỉnh có khoảng cách nhỏ nhất
            int u = node.vertex; // Lấy đỉnh

            // Nếu đỉnh đã được xử lý, bỏ qua
            if (visited[u]) continue;
            visited[u] = true;
           
            // Cập nhật khoảng cách cho các đỉnh kề
            for (Edge e : graph.get(u)) {
                int v = e.to;
                int w = e.weight;

                // Nếu tìm thấy đường đi ngắn hơn
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    parent[v] = u; 
                    pq.add(new Node(v, dist[v]));
                }
            }
        }

        // --- In kết quả ---
        System.out.println("Dijkstra's Algorithm results from source " + src + ":");
        // In khoảng cách và đường đi
        for (int i = 0; i < V; i++) {
            String distance = (dist[i] == Integer.MAX_VALUE ? "∞" : String.valueOf(dist[i]));
            System.out.print("To " + i + ": " + distance); 
            // In đường đi
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println(" (No path)");
            } else {
                List<Integer> path = new ArrayList<>();
                int curr = i;
                // Tạo đường đi
                while (curr != -1) {
                    path.add(curr);
                    curr = parent[curr];
                }
                // Đảo ngược đường đi để đúng thứ tự từ nguồn đến đích
                Collections.reverse(path);
                System.out.println(" (Path: " + path + ")");
            }
        }
    }
}