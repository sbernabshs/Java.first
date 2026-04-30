public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "E");

        System.out.println("Graph:");
        graph.printGraph();

        System.out.println("\nDFS starting from A:");
        graph.dfs("A");

        System.out.println("\nBFS starting from A:");
        graph.bfs("A");
    }
}