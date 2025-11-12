package dijkstra;

/**
 * Lớp biểu diễn một nút trong hàng đợi ưu tiên,
 * implement Comparable để sắp xếp theo khoảng cách (dist).
 */
public class Node implements Comparable<Node> {
    // Chúng ta để public để dễ dàng truy cập
    public int vertex, dist;

    public Node(int vertex, int dist) {
        this.vertex = vertex;
        this.dist = dist;
    }

    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.dist, other.dist);
    }
}