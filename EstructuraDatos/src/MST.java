import java.util.*;

public class MST {
    private final int V; // Número de vértices
    private final int[][] graph; // Matriz de adyacencia

    public MST(int V, int[][] graph) {
        this.V = V;
        this.graph = graph;
    }

    // Algoritmo de Prim
    public void prim() {
        int[] key = new int[V]; // Array para almacenar el peso mínimo de las aristas
        int[] parent = new int[V]; // Array para almacenar el vértice padre
        boolean[] mstSet = new boolean[V]; // Array para mantener la pista de los vértices incluidos en MST

        Arrays.fill(key, Integer.MAX_VALUE);
        key[0] = 0;
        parent[0] = -1;

        for (int count = 0; count < V - 1; count++) {
            int u = minKey(key, mstSet);
            mstSet[u] = true;

            for (int v = 0; v < V; v++) {
                if (graph[u][v] != 0 && mstSet[v] == false && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        System.out.println("Costo del MST usando Prim: " + getMSTWeight(key, parent));
        printMST(parent);
    }

    private int minKey(int[] key, boolean[] mstSet) {
        int min = Integer.MAX_VALUE, min_index = -1;

        for (int v = 0; v < V; v++) {
            if (mstSet[v] == false && key[v] < min) {
                min = key[v];
                min_index = v;
            }
        }

        return min_index;
    }


    private void printMST(int[] parent) {
        System.out.println("Aristas del MST usando Prim:");
        for (int i = 1; i < V; i++) {
            System.out.println(parent[i] + " - " + i + " (" + graph[parent[i]][i] + ")");
        }
    }

    // Algoritmo de Kruskal
    public void kruskal() {
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (graph[i][j] != 0) {
                    edges.add(new Edge(i, j, graph[i][j]));
                }
            }
        }
        Collections.sort(edges);

        int[] parent = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        List<Edge> mst = new ArrayList<>();
        for (Edge edge : edges) {
            int u = find(parent, edge.src);
            int v = find(parent, edge.dest);
            if (u != v) {
                mst.add(edge);
                union(parent, u, v);
            }
        }

        System.out.println("Costo del MST usando Kruskal: " + getMSTWeight(mst));
        printMST(mst);
    }

    private int find(int[] parent, int i) {
        if (parent[i] == i) {
            return i;
        }
        return find(parent, parent[i]);
    }

    private void union(int[] parent, int x, int y) {
        int xroot = find(parent, x);
        int yroot = find(parent, y);
        if (xroot != yroot) {
            parent[yroot] = xroot;
        }
    }

    private int getMSTWeight(List<Edge> mst) {
        int weight = 0;
        for (Edge edge : mst) {
            weight += edge.weight;
        }
        return weight;
    }

    private void printMST(List<Edge> mst) {
        System.out.println("Aristas del MST usando Kruskal:");
        for (Edge edge : mst) {
            System.out.println(edge.src + " - " + edge.dest + " (" + edge.weight + ")");
        }
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 6, 1, 5, 0, 0},
            {6, 0, 2, 0, 5, 0},
            {1, 2, 0, 2, 6, 0},
            {5, 0, 2, 0, 0, 4},
            {0, 5, 6, 0, 0, 3},
            {0, 0, 0, 4, 3, 0}
        };

        MST mst = new MST(6, graph);
        System.out.println("Resultados usando Prim:");
        mst.prim();
        System.out.println("\nResultados usando Kruskal:");
        mst.kruskal();
    }

    private String getMSTWeight(int[] key, int[] parent) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }
}