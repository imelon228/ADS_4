public class Edge {

    private Vertex source;       // The starting vertex of the edge
    private Vertex destination;  // The ending vertex of the edge

    public Edge(Vertex source, Vertex destination) {
        this.source = source;
        this.destination = destination;
    }


    public Vertex getSource() {
        return source;
    }


    public Vertex getDestination() {
        return destination;
    }


    @Override
    public String toString() {
        return source + " -> " + destination;
    }
}

