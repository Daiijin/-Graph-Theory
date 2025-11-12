package dijkstra;   

public class Edge {
    // Lớp biểu diễn một cạnh trong đồ thị
    public int to, weight;

    public Edge(int to, int weight) {
        this.to = to;
        this.weight = weight;
    }
}