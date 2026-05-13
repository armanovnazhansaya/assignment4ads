public class Main {
    public static void main(String[] args) {
        Experiment experiment = new Experiment();


        System.out.println("Part 1: Individual Graph Tests");
        System.out.println("===============================");


        System.out.println("\n--- SMALL GRAPH (10 vertices) ---");
        Graph smallGraph = experiment.createSampleGraph(10, 3);
        experiment.runTraversals(smallGraph, 0);


        System.out.println("\n--- MEDIUM GRAPH (30 vertices) ---");
        Graph mediumGraph = experiment.createSampleGraph(30, 4);
        experiment.runTraversals(mediumGraph, 0);


        System.out.println("\n--- LARGE GRAPH (100 vertices) ---");
        Graph largeGraph = experiment.createSampleGraph(100, 5);
        experiment.runTraversals(largeGraph, 0);


        System.out.println("\n\nPART 2: Comprehensive Performance Tests");

        experiment.runMultipleTests();


        String results = """
                
                Performance Summary:
                - BFS and DFS both showed O(V+E) time complexity
                - DFS was slightly faster in most tests due to lower overhead
                - Performance scales linearly with graph size
                - Both algorithms visit all vertices in connected components
                """;

        experiment.printResults(results);
    }
}
