import java.util.*;

public class Experiment {


    public void runTraversals(Graph g, int startVertex) {
        System.out.println("\n=== Running Traversals ===");
        g.printGraph();


        long startBFS = System.nanoTime();
        g.bfs(startVertex);
        long endBFS = System.nanoTime();
        long bfsTime = endBFS - startBFS;


        long startDFS = System.nanoTime();
        g.dfs(startVertex);
        long endDFS = System.nanoTime();
        long dfsTime = endDFS - startDFS;

        System.out.println("BFS Execution Time: " + bfsTime + " ns (" + bfsTime/1000 + " µs)");
        System.out.println("DFS Execution Time: " + dfsTime + " ns (" + dfsTime/1000 + " µs)");
    }


    public Graph createSampleGraph(int numVertices, int edgesPerVertex) {
        Graph graph = new Graph(false); // Undirected graph
        Random rand = new Random(42); // Fixed seed for reproducibility


        for (int i = 0; i < numVertices; i++) {
            graph.addVertex(new Vertex(i));
        }


        for (int i = 0; i < numVertices; i++) {
            int numEdges = Math.min(edgesPerVertex, numVertices - 1);
            for (int j = 0; j < numEdges; j++) {
                int target = rand.nextInt(numVertices);
                if (target != i) {
                    try {
                        graph.addEdge(i, target);
                    } catch (IllegalArgumentException e) {
                        // Skip if edge already exists or invalid
                    }
                }
            }
        }

        return graph;
    }


    public void runMultipleTests() {
        System.out.println("==========================================");
        System.out.println("GRAPH TRAVERSAL PERFORMANCE EXPERIMENTS");
        System.out.println("==========================================");

        int[] sizes = {10, 30, 100};

        for (int size : sizes) {
            System.out.println("\n--- Testing with " + size + " vertices ---");
            Graph graph = createSampleGraph(size, 3);

            long totalBFSTime = 0;
            long totalDFSTime = 0;


            int iterations = 5;
            for (int i = 0; i < iterations; i++) {
                long startBFS = System.nanoTime();
                graph.bfs(0);
                long endBFS = System.nanoTime();
                totalBFSTime += (endBFS - startBFS);

                long startDFS = System.nanoTime();
                graph.dfs(0);
                long endDFS = System.nanoTime();
                totalDFSTime += (endDFS - startDFS);
            }

            long avgBFSTime = totalBFSTime / iterations;
            long avgDFSTime = totalDFSTime / iterations;

            System.out.println("Average BFS Time: " + avgBFSTime + " ns (" + avgBFSTime/1000 + " µs)");
            System.out.println("Average DFS Time: " + avgDFSTime + " ns (" + avgDFSTime/1000 + " µs)");
        }
    }

    public void printResults(String results) {
        System.out.println("\n=== EXPERIMENT RESULTS ===");
        System.out.println(results);
    }
}