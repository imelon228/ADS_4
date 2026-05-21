
public class Main {

    public static void main(String[] args) {
        Graph smallGraph = new Graph();

        // Add 10 vertices (IDs 0 to 9)
        for (int i = 0; i < 10; i++) {
            smallGraph.addVertex(new Vertex(i));
        }

        // Add edges (directed)
        smallGraph.addEdge(0, 1, 4);
        smallGraph.addEdge(0, 2, 2);
        smallGraph.addEdge(1, 3, 3);
        smallGraph.addEdge(1, 4,1);
        smallGraph.addEdge(2, 5,6);
        smallGraph.addEdge(2, 6,3);
        smallGraph.addEdge(3, 7,2);
        smallGraph.addEdge(4, 7,3);
        smallGraph.addEdge(5, 8,4);
        smallGraph.addEdge(6, 9,6);
        smallGraph.addEdge(7, 9,5);
        smallGraph.addEdge(8, 9,1);

        System.out.println("\n--- Dijkstra Shortest Paths (Small Graph) ---");
        smallGraph.dijkstra(0);

        // Print the adjacency list so we can see the structure
        smallGraph.printGraph();

        // Run BFS and DFS on small graph (show traversal order)
        System.out.println("--- Traversal Order (Small Graph) ---");
        smallGraph.bfs(0);
        smallGraph.dfs(0);
        System.out.println();


        Graph mediumGraph = new Graph();

        for (int i = 0; i < 30; i++) {
            mediumGraph.addVertex(new Vertex(i));
        }

        // Create a connected graph with ~50 edges
        for (int i = 0; i < 29; i++) {
            mediumGraph.addEdge(i, i + 1, (i % 9) + 1);       // chain
        }
        for (int i = 0; i < 28; i += 2) {
            mediumGraph.addEdge(i, i + 2, (i % 9) + 1);        // skip-one edges
        }
        for (int i = 0; i < 25; i += 3) {
            mediumGraph.addEdge(i, i + 3, (i % 9) + 1);        // skip-two edges
        }

        System.out.println("Vertices: " + mediumGraph.getVertexCount()
                + " | Edges: " + mediumGraph.getEdgeCount() + "\n");

        System.out.println("--- Traversal Order (Medium Graph) ---");
        mediumGraph.bfs(0);
        mediumGraph.dfs(0);
        System.out.println();



        Graph largeGraph = new Graph();

        for (int i = 0; i < 100; i++) {
            largeGraph.addVertex(new Vertex(i));
        }

        // Chain + skip edges to get ~250 edges
        for (int i = 0; i < 99; i++) {
            largeGraph.addEdge(i, i + 1, (i % 9) + 1);
        }
        for (int i = 0; i < 98; i += 2) {
            largeGraph.addEdge(i, i + 2, (i % 9) + 1);
        }
        for (int i = 0; i < 97; i += 3) {
            largeGraph.addEdge(i, i + 3, (i % 9) + 1);
        }
        for (int i = 0; i < 96; i += 4) {
            largeGraph.addEdge(i, i + 4, (i % 9) + 1);
        }

        System.out.println("Vertices: " + largeGraph.getVertexCount()
                + " | Edges: " + largeGraph.getEdgeCount() + "\n");

        // For large graph — only show timing, not full traversal order
        System.out.println("--- Execution Time (Large Graph) ---");

        long bfsStart = System.nanoTime();
        largeGraph.bfs(0);
        long bfsEnd = System.nanoTime();

        long dfsStart = System.nanoTime();
        largeGraph.dfs(0);
        long dfsEnd = System.nanoTime();



        System.out.println("BFS time: " + (bfsEnd - bfsStart) + " ns");
        System.out.println("DFS time: " + (dfsEnd - dfsStart) + " ns");
        System.out.println();


        Experiment experiment = new Experiment();
        experiment.runMultipleTests();
        experiment.printResults();


        System.out.println("Small graph dijkstra algotithm");
        long smalldijkstraStart = System.nanoTime();
        smallGraph.dijkstra(0);
        long smalldijkstraEnd = System.nanoTime();
        System.out.println("Dijkstra time: " + (smalldijkstraEnd - smalldijkstraStart) + " ns");

        System.out.println("Medium graph dijkstra algorithm");
        long mediumdijkstraStart = System.nanoTime();
        mediumGraph.dijkstra(0);
        long mediumdijkstraEnd = System.nanoTime();
        System.out.println("Dijkstra time: " + (mediumdijkstraEnd - mediumdijkstraStart) + " ns");

        System.out.println("Large graph dijkstra algorithm");
        long largedijkstraStart = System.nanoTime();
        largeGraph.dijkstra(0);
        long largedijkstraEnd = System.nanoTime();
        System.out.println("Dijkstra time: " + (largedijkstraEnd - largedijkstraStart) + " ns");
    }

}