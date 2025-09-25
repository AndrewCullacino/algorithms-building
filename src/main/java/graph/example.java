public class example {
    public static void main(String[] args) {
        // 1. Simple Undirected Graph
        System.out.println("=== Undirected Unweighted Graph ===");
        Graph<String> undirectedGraph = Graph.createUndirected();
        undirectedGraph.addEdge("A", "B");
        undirectedGraph.addEdge("B", "C");
        undirectedGraph.addEdge("A", "C");
        undirectedGraph.printGraph();
        
        // 2. Directed Graph
        System.out.println("\n=== Directed Unweighted Graph ===");
        Graph<Integer> directedGraph = Graph.createDirected();
        directedGraph.addEdge(1, 2);
        directedGraph.addEdge(2, 3);
        directedGraph.addEdge(3, 1);
        directedGraph.printGraph();
        
        // 3. Weighted Undirected Graph
        System.out.println("\n=== Undirected Weighted Graph ===");
        Graph<String> weightedGraph = Graph.createUndirectedWeighted();
        weightedGraph.addEdge("NYC", "LA", 2445.0);
        weightedGraph.addEdge("NYC", "Chicago", 790.0);
        weightedGraph.addEdge("Chicago", "LA", 2015.0);
        weightedGraph.printGraph();
        
        // 4. Directed Weighted Graph (Most Complex)
        System.out.println("\n=== Directed Weighted Graph ===");
        Graph<String> directedWeightedGraph = Graph.createDirectedWeighted();
        directedWeightedGraph.addEdge("Start", "A", 5.0);
        directedWeightedGraph.addEdge("Start", "B", 3.0);
        directedWeightedGraph.addEdge("A", "End", 2.0);
        directedWeightedGraph.addEdge("B", "End", 4.0);
        directedWeightedGraph.printGraph();
        
        // Demonstrate graph operations
        System.out.println("\n=== Graph Operations ===");
        System.out.println("Neighbors of 'Start': " + directedWeightedGraph.getNeighbors("Start"));
        System.out.println("Weight from Start to A: " + directedWeightedGraph.getWeight("Start", "A"));
        System.out.println("Has edge Start -> B: " + directedWeightedGraph.hasEdge("Start", "B"));
        System.out.println("Out-degree of Start: " + directedWeightedGraph.getOutDegree("Start"));
        System.out.println("In-degree of End: " + directedWeightedGraph.getInDegree("End"));
    }
}
