public class Experiment {

    // Stores results: [graphIndex][0=BFS, 1=DFS] = time in nanoseconds
    private long[][] results;

    // Labels for each graph size tested
    private String[] labels;

    // Number of graphs tested
    private int testCount;


    public Experiment() {
        results = new long[10][2];
        labels  = new String[10];
        testCount = 0;
    }


    public void runTraversals(Graph g, String label) {
        System.out.println("----------------------------------------");
        System.out.println("Graph: " + label);
        System.out.println("Vertices: " + g.getVertexCount() + " | Edges: " + g.getEdgeCount());
        System.out.println("----------------------------------------");

        // --- BFS timing ---
        long bfsStart = System.nanoTime();
        g.bfs(0);
        long bfsEnd = System.nanoTime();
        long bfsTime = bfsEnd - bfsStart;

        // --- DFS timing ---
        long dfsStart = System.nanoTime();
        g.dfs(0);
        long dfsEnd = System.nanoTime();
        long dfsTime = dfsEnd - dfsStart;

        // Print individual timing
        System.out.println("  BFS time: " + bfsTime + " ns (" + (bfsTime / 1_000) + " µs)");
        System.out.println("  DFS time: " + dfsTime + " ns (" + (dfsTime / 1_000) + " µs)");
        System.out.println();

        // Store result for the summary table
        if (testCount < results.length) {
            results[testCount][0] = bfsTime;
            results[testCount][1] = dfsTime;
            labels[testCount]     = label;
            testCount++;
        }
    }


    public void runMultipleTests() {
        // --- Small Graph: 10 vertices ---
        Graph small = buildGraph(10, 15);
        runTraversals(small, "Small (10 vertices)");

        // --- Medium Graph: 30 vertices ---
        Graph medium = buildGraph(30, 60);
        runTraversals(medium, "Medium (30 vertices)");

        // --- Large Graph: 100 vertices ---
        Graph large = buildGraph(100, 250);
        runTraversals(large, "Large (100 vertices)");
    }

    private Graph buildGraph(int vertexCount, int edgeCount) {
        Graph g = new Graph();

        // Step 1: add all vertices
        for (int i = 0; i < vertexCount; i++) {
            g.addVertex(new Vertex(i));
        }

        // Step 2: add a chain to ensure graph is connected
        for (int i = 0; i < vertexCount - 1; i++) {
            g.addEdge(i, i + 1, (i % 9) + 1);
        }

        // Step 3: add extra edges using a deterministic pattern
        int added = vertexCount - 1; // already added from chain
        int step = 2;
        int from = 0;
        int i = 0;
        while (added < edgeCount) {
            int to = (from + step) % vertexCount;
            if (from != to) {
                g.addEdge(from, to, (i % 9) + 1);
                added++;
            }
            from = (from + 1) % vertexCount;
            if (from == 0) step++;
            if (step >= vertexCount) break;
            i++;
        }

        return g;
    }


    public void printResults() {
        System.out.println("========================================");
        System.out.println("         PERFORMANCE SUMMARY TABLE      ");
        System.out.println("========================================");
        System.out.printf("%-22s | %15s | %15s | %10s%n",
                "Graph Size", "BFS Time (ns)", "DFS Time (ns)", "Faster");
        System.out.println("-".repeat(70));

        for (int i = 0; i < testCount; i++) {
            long bfs = results[i][0];
            long dfs = results[i][1];
            String faster = (bfs <= dfs) ? "BFS" : "DFS";
            System.out.printf("%-22s | %15d | %15d | %10s%n",
                    labels[i], bfs, dfs, faster);
        }

        System.out.println("-".repeat(70));
        System.out.println();

        // Analysis observations
        System.out.println("=== ANALYSIS OBSERVATIONS ===");
        System.out.println("1. Both BFS and DFS have O(V + E) time complexity.");
        System.out.println("2. As graph size increases, execution time grows proportionally.");
        System.out.println("3. BFS uses a Queue (iterative) — slightly more memory overhead.");
        System.out.println("4. DFS uses recursion (call stack) — faster in practice for sparse graphs.");
        System.out.println("5. BFS is preferred when finding shortest paths (fewest hops).");
        System.out.println("6. DFS limitations: can hit stack overflow on very deep/large graphs.");
        System.out.println("   Solution: use an explicit Stack instead of recursion for large inputs.");
    }
}