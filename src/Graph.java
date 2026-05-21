import java.util.*;

public class Graph {

    // Adjacency list: maps each vertex ID to its list of neighbors
    //private Map<Integer, List<Vertex>> adjacencyList;
    private Map<Integer, List<Edge>> adjacencyList;   // ← List<Edge> not List<Vertex>

    // Stores all vertices in the graph by their ID
    private Map<Integer, Vertex> vertices;


    public Graph() {
        adjacencyList = new HashMap<>();
        vertices = new HashMap<>();
    }

    public void addVertex(Vertex v) {
        // Only add if this ID is not already present
        if (!vertices.containsKey(v.getId())) {
            vertices.put(v.getId(), v);
            adjacencyList.put(v.getId(), new ArrayList<>());
        }
    }


    public void addEdge(int from, int to, int weight) {
        // Safety check: both vertices must exist
        if (!vertices.containsKey(from) || !vertices.containsKey(to)) {
            System.out.println("Error: vertex " + from + " or " + to + " does not exist.");
            return;
        }

        // Get the destination vertex object and add it to the source's neighbor list
        Vertex source      = vertices.get(from);
        Vertex destination = vertices.get(to);
        Edge edge = new Edge(source, destination, weight); // ← create Edge object
        adjacencyList.get(from).add(edge);
    }


    public void printGraph() {
        System.out.println("=== Graph Adjacency List ===");
        // Sort by vertex ID for consistent, readable output
        List<Integer> sortedKeys = new ArrayList<>(adjacencyList.keySet());
        Collections.sort(sortedKeys);

        for (int id : sortedKeys) {
            List<Edge> neighbors = adjacencyList.get(id);
            System.out.print("V" + id + " -> ");
            if (neighbors.isEmpty()) {
                System.out.print("[none]");
            } else {
                for (int i = 0; i < neighbors.size(); i++) {
                    System.out.print(neighbors.get(i));
                    if (i < neighbors.size() - 1) System.out.print(", ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }


    public void bfs(int start) {
        if (!vertices.containsKey(start)) {
            System.out.println("BFS Error: vertex " + start + " not found.");
            return;
        }

        System.out.print("BFS from V" + start + ": ");

        Set<Integer> visited = new HashSet<>();  // Tracks visited vertex IDs
        Queue<Vertex> queue = new LinkedList<>(); // FIFO queue for BFS

        // Step 1: initialize with start vertex
        Vertex startVertex = vertices.get(start);
        visited.add(start);
        queue.add(startVertex);

        // Step 2: process the queue
        while (!queue.isEmpty()) {
            // Remove front vertex and process it
            Vertex current = queue.poll();
            System.out.print(current + " ");

            // Step 3: visit all unvisited neighbors
            for (Edge edge : adjacencyList.get(current.getId())) {
                Vertex neighbor = edge.getDestination();
                if (!visited.contains(neighbor.getId())) {
                    visited.add(neighbor.getId());   // Mark as visited before adding to queue
                    queue.add(neighbor);              // Add to end of queue (explore later)
                }
            }
        }
        System.out.println();
    }


    public void dfs(int start) {
        if (!vertices.containsKey(start)) {
            System.out.println("DFS Error: vertex " + start + " not found.");
            return;
        }

        System.out.print("DFS from V" + start + ": ");

        Set<Integer> visited = new HashSet<>(); // Tracks visited vertex IDs
        dfsHelper(start, visited);              // Launch recursive DFS

        System.out.println();
    }


    private void dfsHelper(int currentId, Set<Integer> visited) {
        // Mark this vertex as visited and process it
        visited.add(currentId);
        System.out.print(vertices.get(currentId) + " ");

        // Recursively visit each unvisited neighbor (go deeper)
        for (Edge edge : adjacencyList.get(currentId)) {
            Vertex neighbor = edge.getDestination();
            if (!visited.contains(neighbor.getId())) {
                dfsHelper(neighbor.getId(), visited); // Recurse deeper
            }
        }
        // When no unvisited neighbors remain, this call returns (backtrack)
    }


    public int getVertexCount() {
        return vertices.size();
    }


    public int getEdgeCount() {
        int count = 0;
        for (List<Edge> neighbors : adjacencyList.values()) {
            count += neighbors.size();
        }
        return count;
    }



    public void dijkstra(int start) {
        int n = vertices.size();

        int[] dist    = new int[n];      // shortest distance from start to each vertex
        boolean[] visited = new boolean[n]; // whether vertex has been finalized
        int[] prev    = new int[n];      // previous vertex in shortest path (for path printing)

        // Step 1: initialize all distances to infinity
        for (int i = 0; i < n; i++) {
            dist[i]    = Integer.MAX_VALUE;  // infinity
            visited[i] = false;
            prev[i]    = -1;                 // no previous vertex yet
        }
        dist[start] = 0;  // distance from start to itself = 0

        // Step 2: repeat for every vertex
        for (int i = 0; i < n; i++) {

            // Step 2a: find unvisited vertex with the smallest distance
            int u = -1;
            for (int v = 0; v < n; v++) {
                if (!visited[v] && (u == -1 || dist[v] < dist[u])) {
                    u = v;
                }
            }

            if (dist[u] == Integer.MAX_VALUE) break; // remaining vertices unreachable

            // Step 2b: mark as visited (finalized)
            visited[u] = true;

            // Step 2c: update neighbors
            for (Edge edge : adjacencyList.get(u)) {
                int neighbor = edge.getDestination().getId();
                int newDist  = dist[u] + edge.getWeight();

                if (newDist < dist[neighbor]) {       // found a shorter path!
                    dist[neighbor] = newDist;
                    prev[neighbor] = u;               // remember how we got here
                }
            }
        }

        // Step 3: print results
        System.out.println("=== Dijkstra from V" + start + " ===");
        for (int i = 0; i < n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("V" + start + " -> V" + i + " : unreachable");
            } else {
                System.out.print("V" + start + " -> V" + i
                        + " : distance = " + dist[i] + "  |  path: ");
                printPath(prev, i);
                System.out.println();
            }
        }
    }

    private void printPath(int[] prev, int v) {
        if (prev[v] == -1) {
            System.out.print("V" + v);
            return;
        }
        printPath(prev, prev[v]);
        System.out.print(" -> V" + v);
    }


    public Map<Integer, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }
}