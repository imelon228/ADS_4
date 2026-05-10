import java.util.*;

public class Graph {

    // Adjacency list: maps each vertex ID to its list of neighbors
    private Map<Integer, List<Vertex>> adjacencyList;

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


    public void addEdge(int from, int to) {
        // Safety check: both vertices must exist
        if (!vertices.containsKey(from) || !vertices.containsKey(to)) {
            System.out.println("Error: vertex " + from + " or " + to + " does not exist.");
            return;
        }

        // Get the destination vertex object and add it to the source's neighbor list
        Vertex destination = vertices.get(to);
        adjacencyList.get(from).add(destination);
    }


    public void printGraph() {
        System.out.println("=== Graph Adjacency List ===");
        // Sort by vertex ID for consistent, readable output
        List<Integer> sortedKeys = new ArrayList<>(adjacencyList.keySet());
        Collections.sort(sortedKeys);

        for (int id : sortedKeys) {
            List<Vertex> neighbors = adjacencyList.get(id);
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
            for (Vertex neighbor : adjacencyList.get(current.getId())) {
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
        for (Vertex neighbor : adjacencyList.get(currentId)) {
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
        for (List<Vertex> neighbors : adjacencyList.values()) {
            count += neighbors.size();
        }
        return count;
    }


    public Map<Integer, List<Vertex>> getAdjacencyList() {
        return adjacencyList;
    }
}