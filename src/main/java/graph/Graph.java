import java.util.*;

/**
 * Graph implementation supporting:
 * - Directed/Undirected graphs
 * - Weighted/Unweighted graphs
 * - Generic vertex types
 */
public class Graph<T> {
    private final boolean isDirected;
    private final boolean isWeighted;
    private final Map<T, List<Edge<T>>> adjacencyList;
    
    // Edge class to represent connections
    public static class Edge<T> {
        private final T destination;
        private final double weight;
        
        public Edge(T destination, double weight) {
            this.destination = destination;
            this.weight = weight;
        }
        
        public Edge(T destination) {
            this(destination, 1.0); // Default weight for unweighted edges
        }
        
        public T getDestination() { return destination; }
        public double getWeight() { return weight; }
        
        @Override
        public String toString() {
            return destination + (weight != 1.0 ? "(" + weight + ")" : "");
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Edge)) return false;
            Edge<?> edge = (Edge<?>) obj;
            return Objects.equals(destination, edge.destination) && 
                   Double.compare(edge.weight, weight) == 0;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(destination, weight);
        }
    }
    
    // Factory methods for different graph types
    public static <T> Graph<T> createUndirected() {
        return new Graph<>(false, false);
    }
    
    public static <T> Graph<T> createDirected() {
        return new Graph<>(true, false);
    }
    
    public static <T> Graph<T> createUndirectedWeighted() {
        return new Graph<>(false, true);
    }
    
    public static <T> Graph<T> createDirectedWeighted() {
        return new Graph<>(true, true);
    }
    
    // Private constructor
    private Graph(boolean isDirected, boolean isWeighted) {
        this.isDirected = isDirected;
        this.isWeighted = isWeighted;
        this.adjacencyList = new HashMap<>();
    }
    
    // Add vertex
    public void addVertex(T vertex) {
        adjacencyList.putIfAbsent(vertex, new ArrayList<>());
    }
    
    // Add edge methods
    public void addEdge(T src, T dest) {
        if (isWeighted) {
            throw new UnsupportedOperationException("Use addEdge(src, dest, weight) for weighted graphs");
        }
        addEdgeInternal(src, dest, 1.0);
    }
    
    public void addEdge(T src, T dest, double weight) {
        if (!isWeighted) {
            throw new UnsupportedOperationException("Use addEdge(src, dest) for unweighted graphs");
        }
        addEdgeInternal(src, dest, weight);
    }
    
    private void addEdgeInternal(T src, T dest, double weight) {
        addVertex(src);
        addVertex(dest);
        
        adjacencyList.get(src).add(new Edge<>(dest, weight));
        
        if (!isDirected) {
            adjacencyList.get(dest).add(new Edge<>(src, weight));
        }
    }
    
    // Remove edge
    public void removeEdge(T src, T dest) {
        if (adjacencyList.containsKey(src)) {
            adjacencyList.get(src).removeIf(edge -> edge.destination.equals(dest));
        }
        
        if (!isDirected && adjacencyList.containsKey(dest)) {
            adjacencyList.get(dest).removeIf(edge -> edge.destination.equals(src));
        }
    }
    
    // Remove vertex
    public void removeVertex(T vertex) {
        if (!adjacencyList.containsKey(vertex)) return;
        
        // Remove all edges to this vertex
        for (T v : adjacencyList.keySet()) {
            adjacencyList.get(v).removeIf(edge -> edge.destination.equals(vertex));
        }
        
        // Remove the vertex itself
        adjacencyList.remove(vertex);
    }
    
    // Get all vertices
    public Set<T> getVertices() {
        return adjacencyList.keySet();
    }
    
    // Get edges from a vertex
    public List<Edge<T>> getEdges(T vertex) {
        return adjacencyList.getOrDefault(vertex, new ArrayList<>());
    }
    
    // Get neighbors (destinations only)
    public List<T> getNeighbors(T vertex) {
        return getEdges(vertex).stream()
                .map(Edge::getDestination)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    // Get edge weight
    public double getWeight(T src, T dest) {
        return getEdges(src).stream()
                .filter(edge -> edge.destination.equals(dest))
                .mapToDouble(Edge::getWeight)
                .findFirst()
                .orElse(-1.0); // -1 indicates no edge
    }
    
    // Check if edge exists
    public boolean hasEdge(T src, T dest) {
        return getEdges(src).stream()
                .anyMatch(edge -> edge.destination.equals(dest));
    }
    
    // Check if vertex exists
    public boolean hasVertex(T vertex) {
        return adjacencyList.containsKey(vertex);
    }
    
    // Get degree of a vertex
    public int getDegree(T vertex) {
        if (!isDirected) {
            return getEdges(vertex).size();
        } else {
            return getOutDegree(vertex) + getInDegree(vertex);
        }
    }
    
    // Get out-degree (for directed graphs)
    public int getOutDegree(T vertex) {
        return getEdges(vertex).size();
    }
    
    // Get in-degree (for directed graphs)
    public int getInDegree(T vertex) {
        if (!isDirected) {
            return getDegree(vertex);
        }
        
        return (int) adjacencyList.values().stream()
                .flatMap(List::stream)
                .filter(edge -> edge.destination.equals(vertex))
                .count();
    }
    
    // Get number of vertices
    public int getVertexCount() {
        return adjacencyList.size();
    }
    
    // Get number of edges
    public int getEdgeCount() {
        int count = adjacencyList.values().stream()
                .mapToInt(List::size)
                .sum();
        
        return isDirected ? count : count / 2;
    }
    
    // Graph properties
    public boolean isDirected() { return isDirected; }
    public boolean isWeighted() { return isWeighted; }
    public boolean isEmpty() { return adjacencyList.isEmpty(); }
    
    // Print the graph
    public void printGraph() {
        System.out.println("Graph Type: " + 
                (isDirected ? "Directed" : "Undirected") + ", " +
                (isWeighted ? "Weighted" : "Unweighted"));
        System.out.println("Vertices: " + getVertexCount() + ", Edges: " + getEdgeCount());
        System.out.println();
        
        for (T vertex : adjacencyList.keySet()) {
            System.out.print("Vertex " + vertex + ": ");
            List<Edge<T>> edges = adjacencyList.get(vertex);
            if (edges.isEmpty()) {
                System.out.print("(no connections)");
            } else {
                for (Edge<T> edge : edges) {
                    System.out.print(edge + " ");
                }
            }
            System.out.println();
        }
    }
    
    // Get a string representation
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph{")
          .append("directed=").append(isDirected)
          .append(", weighted=").append(isWeighted)
          .append(", vertices=").append(getVertexCount())
          .append(", edges=").append(getEdgeCount())
          .append("}");
        return sb.toString();
    }
}

