public class Edge {
    private Vertex source;
    private Vertex destination;
    private int weight;          // ← ADD THIS

    public Edge(Vertex source, Vertex destination, int weight) {  // ← ADD weight param
        this.source = source;
        this.destination = destination;
        this.weight = weight;    // ← ADD THIS
    }

    public int getWeight() {     // ← ADD THIS getter
        return weight;
    }

    public Vertex getSource() {
        return source;
    }


    public Vertex getDestination() {
        return destination;
    }


    @Override
    public String toString() {
        return source + " -> " + destination + " (w=" + weight + ")"; // update
    }
}
