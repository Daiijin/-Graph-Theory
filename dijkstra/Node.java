package dijkstra;  

public class Node implements Comparable<Node> {
    public int vertex, dist;
    // Constructor
    public Node(int vertex, int dist) {
        this.vertex = vertex;
        this.dist = dist;
    }

    // So sánh hai Node dựa trên khoảng cách
    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.dist, other.dist);
    }
}