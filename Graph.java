import java.util.*;

public class Graph {
    private Map<Integer, Vertex> vertices;
    private Map<Vertex, List<Vertex>> adjacencyList;
    private boolean isDirected;

    public Graph(boolean isDirected) {
        this.isDirected = isDirected;
        this.vertices = new HashMap<>();
        this.adjacencyList = new HashMap<>();
    }


    public void addVertex(Vertex v) {
        if (!vertices.containsKey(v.getId())) {
            vertices.put(v.getId(), v);
            adjacencyList.put(v, new ArrayList<>());
        }
    }


    public void addEdge(int fromId, int toId) {
        Vertex from = vertices.get(fromId);
        Vertex to = vertices.get(toId);

        if (from == null || to == null) {
            throw new IllegalArgumentException("Vertex not found!");
        }

        adjacencyList.get(from).add(to);


        if (!isDirected) {
            adjacencyList.get(to).add(from);
        }
    }


    public void bfs(int startId) {
        Vertex start = vertices.get(startId);
        if (start == null) {
            System.out.println("Start vertex not found!");
            return;
        }

        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();
        List<Integer> traversalOrder = new ArrayList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            Vertex current = queue.poll();
            traversalOrder.add(current.getId());

            for (Vertex neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        System.out.println("BFS Traversal Order: " + traversalOrder);
    }


    public void dfs(int startId) {
        Vertex start = vertices.get(startId);
        if (start == null) {
            System.out.println("Start vertex not found!");
            return;
        }

        Set<Vertex> visited = new HashSet<>();
        List<Integer> traversalOrder = new ArrayList<>();

        dfsHelper(start, visited, traversalOrder);

        System.out.println("DFS Traversal Order: " + traversalOrder);
    }


    private void dfsHelper(Vertex current, Set<Vertex> visited, List<Integer> traversalOrder) {
        visited.add(current);
        traversalOrder.add(current.getId());

        for (Vertex neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited, traversalOrder);
            }
        }
    }


    public void printGraph() {
        System.out.println("\nGraph Structure (Adjacency List):");
        for (Map.Entry<Vertex, List<Vertex>> entry : adjacencyList.entrySet()) {
            System.out.print(entry.getKey() + " -> ");
            for (Vertex neighbor : entry.getValue()) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    public Map<Integer, Vertex> getVertices() {
        return vertices;
    }
}