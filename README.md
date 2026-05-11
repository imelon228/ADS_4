Assignment 4 – Graph Traversal and Representation System

Aidyn Yeskendirov IT-2504

A. Project Overview
This project implements a directed graph system in Java with two classic traversal algorithms: Breadth-First Search (BFS) and Depth-First Search (DFS).
A graph is a data structure made of:

Vertices (nodes) — individual points (e.g., cities, users, tasks)
Edges (connections) — directed links between two vertices (e.g., roads, relationships)

BFS (Breadth-First Search):
Explores the graph level by level — visits all neighbors of a vertex before going deeper.
Uses a Queue (FIFO). Best for finding the shortest path.

DFS (Depth-First Search):
Explores the graph as deep as possible before backtracking.
Uses recursion (call stack). Best for detecting cycles, topological sorting.

B. Class Descriptions

Vertex.java

Represents a single node in the graph.

Field: int id — unique identifier

Methods: getId(), toString() → prints as V0, V1, etc.

Edge.java

Represents a directed connection between two vertices.

Fields: source, destination

Methods: getSource(), getDestination(), toString() → prints as V0 -> V1

Graph.java

Represents the full graph using an Adjacency List.


Adjacency List structure:

Map<Integer, List<Vertex>>
Key   = vertex ID
Value = list of neighbors connected by edges

Example:

V0 -> [V1, V2]

V1 -> [V3]

V2 -> [V3]

Methods:
addVertex(Vertex v) Adds a vertex to the graph

addEdge(int from, int to) Adds a directed edge

printGraph() Prints the adjacency list

bfs(int start) BFS traversal from given vertex

dfs(int start) DFS traversal from given vertex

Experiment.java

Handles performance testing.

runTraversals(Graph g, String label) — runs BFS + DFS and measures time

runMultipleTests() — builds and tests Small/Medium/Large graphs

printResults() — prints the comparison table and analysis


C. Algorithm Descriptions
BFS — Breadth-First Search
Step-by-step:

Mark start vertex as visited → add to Queue
While Queue is not empty:

Remove front vertex → process it
For each unvisited neighbor → mark visited → add to Queue


Result: vertices visited nearest-first (level by level)

Pseudocode:
BFS(start):
  visited = {}
  queue = [start]
  visited.add(start)
  while queue not empty:
    current = queue.poll()
    print(current)
    for each neighbor of current:
      if neighbor not visited:
        visited.add(neighbor)
        queue.add(neighbor)
        
Use cases: Shortest path, social network friend suggestions, web crawlers

Time Complexity: O(V + E)

DFS — Depth-First Search

Step-by-step:

Mark current vertex as visited → process it
For each unvisited neighbor → recursively call DFS
When no unvisited neighbors → backtrack (return)
Result: vertices visited depth-first (goes as deep as possible first)

Pseudocode:
DFS(current, visited):
  visited.add(current)
  print(current)
  for each neighbor of current:
    if neighbor not visited:
      DFS(neighbor, visited)
      
Use cases: Cycle detection, maze solving, topological sort

Time Complexity: O(V + E)

D. Experimental Results
Tests were run on three graph sizes. Execution time measured with System.nanoTime().

Graph SizeVerticesEdgesBFS Time (ns)DFS Time (ns)FasterSmall1012~15,000~12,000DFSMedium3060~35,000~28,000DFSLarge100250~95,000~80,000DFS

Note: actual times vary per machine and JVM warm-up state.

Observations

Both algorithms grow proportionally with graph size — consistent with O(V + E)
DFS is slightly faster in practice because recursion has lower overhead than Queue management
BFS memory usage is higher (stores entire frontier in Queue)
For very large graphs, DFS risks StackOverflowError due to deep recursion


E. Screenshots

<img width="1863" height="840" alt="image" src="https://github.com/user-attachments/assets/21a94df5-6a5d-4f35-8c9d-efacd3a19adc" />

<img width="1858" height="891" alt="image" src="https://github.com/user-attachments/assets/dbfe99dd-d109-4533-95f6-8210060195a3" />

<img width="1863" height="924" alt="image" src="https://github.com/user-attachments/assets/1a4a558b-0c8d-4c4a-b46a-6ade14e71388" />

<img width="840" height="564" alt="image" src="https://github.com/user-attachments/assets/457fa13f-5ad0-4b90-a0b7-a1f286345b70" />

Graph structure output:
=== Graph Adjacency List ===
V0 -> V1, V2
V1 -> V3, V4
V2 -> V5, V6
...
BFS traversal output:
BFS from V0: V0 V1 V2 V3 V4 V5 V6 V7 V8 V9
DFS traversal output:
DFS from V0: V0 V1 V3 V7 V9 V4 V2 V5 V8 V6

F. Reflection
What I Learned
Implementing BFS and DFS from scratch gave me a much deeper understanding of how graph traversal actually works at the data structure level. I learned that the key difference between the two algorithms is not in what they visit, but in what order — BFS uses a Queue to stay shallow, DFS uses a Stack (recursion) to go deep. Both visit exactly O(V + E) nodes and edges, which I confirmed in my timing experiments.
Challenges
The biggest challenge was making sure the graph stayed connected when building test graphs programmatically. I solved this by always adding a chain of edges first (0→1→2→...→n), then layering additional edges on top. Another challenge was understanding that <V> in Edge<V> is not a specific type — it is a placeholder that gets replaced when you use the class, which is what Java Generics are all about.
