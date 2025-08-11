package graph;

import java.util.Arrays;

public class DijkstraGraphMatrix {
    static int[][] adjacencyMatrix;
    static int numVertices;

    public DijkstraGraphMatrix(int numVertices) {
        DijkstraGraphMatrix.numVertices = numVertices;
        adjacencyMatrix = new int[numVertices][numVertices];
    }

    public static void addEdge(int src, int dest, int weight) {
        adjacencyMatrix[src][dest] = weight;
    }

    public static void dijkstra(int startVertex) {
        int[] dist = new int[numVertices];
        boolean[] visited = new boolean[numVertices];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[startVertex] = 0;

        for (int i = 0; i < numVertices - 1; i++) {
            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < numVertices; v++) {
                if (!visited[v] && adjacencyMatrix[u][v] != 0 &&
                    dist[u] != Integer.MAX_VALUE &&
                    dist[u] + adjacencyMatrix[u][v] < dist[v]) {
                    dist[v] = dist[u] + adjacencyMatrix[u][v];
                }
            }
        }

        printSolution(dist, startVertex);
    }

    private static int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIndex = -1;

        for (int v = 0; v < numVertices; v++) {
            if (!visited[v] && dist[v] < min) {
                min = dist[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    private static void printSolution(int[] dist, int startVertex) {
        System.out.println("Vertex\tDistance from Source " + startVertex);
        for (int i = 0; i < numVertices; i++) {
            System.out.println(i + "\t\t" + dist[i]);
        }
    }

    public static void main(String[] args) {
        DijkstraGraphMatrix graph = new DijkstraGraphMatrix(6);
        addEdge(0, 1, 4);
        addEdge(0, 2, 2);
        addEdge(1, 2, 5);
        addEdge(1, 3, 10);
        addEdge(2, 4, 3);
        addEdge(4, 3, 4);

        dijkstra(0); // Start from vertex 0
    }
}
