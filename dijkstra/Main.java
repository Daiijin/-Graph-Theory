package dijkstra;
import java.util.List;
import java.util.ArrayList;

/**
 * Lớp chính để chạy chương trình.
 */
public class Main {

    public static void main(String[] args) {
        int V = 5;
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        // Thêm cạnh (đồ thị có hướng)
        graph.get(0).add(new Edge(1, 9));
        graph.get(0).add(new Edge(2, 6));
        graph.get(0).add(new Edge(3, 5));
        graph.get(0).add(new Edge(4, 3));
        graph.get(2).add(new Edge(1, 2));
        graph.get(2).add(new Edge(3, 4));

        // Gọi phương thức dijkstra từ lớp Dijkstra
        Dijkstra.dijkstra(graph, 0);
    }
}