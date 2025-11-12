package dijkstra;
/**
 * Lớp biểu diễn một cạnh trong đồ thị.
 */
public class Edge {
    // Chúng ta để public để dễ dàng truy cập từ lớp Dijkstra
    public int to, weight; 

    public Edge(int to, int weight) {
        this.to = to;
        this.weight = weight;
    }
}