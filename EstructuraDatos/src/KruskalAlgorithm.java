import java.util.*;

public class KruskalAlgorithm {

    // ----------- Clase para representar una arista -----------
    static class Edge implements Comparable<Edge> {
        int src, dest, weight;
        Edge(int s, int d, int w) {
            src = s; dest = d; weight = w;
        }
        @Override
        public int compareTo(Edge o) {
            return this.weight - o.weight;
        }
    }

    // ----------- Estructura para Union-Find -----------
    static class Subset {
        int parent, rank;
    }

    static int find(Subset subsets[], int i) {
        if (subsets[i].parent != i)
            subsets[i].parent = find(subsets, subsets[i].parent);
        return subsets[i].parent;
    }

    static void union(Subset subsets[], int x, int y) {
        int xroot = find(subsets, x);
        int yroot = find(subsets, y);

        if (subsets[xroot].rank < subsets[yroot].rank)
            subsets[xroot].parent = yroot;
        else if (subsets[xroot].rank > subsets[yroot].rank)
            subsets[yroot].parent = xroot;
        else {
            subsets[yroot].parent = xroot;
            subsets[xroot].rank++;
        }
    }

    // ----------- Algoritmo de Kruskal -----------
    static void kruskalMST(List<Edge> edges, int V) {
        Collections.sort(edges); // Ordenar aristas por peso

        Subset subsets[] = new Subset[V];
        for (int v = 0; v < V; v++) {
            subsets[v] = new Subset();
            subsets[v].parent = v;
            subsets[v].rank = 0;
        }

        List<Edge> result = new ArrayList<>(); // Aristas seleccionadas
        int discarded = 0;                     // Aristas descartadas
        int e = 0, i = 0;

        while (e < V - 1 && i < edges.size()) {
            Edge next = edges.get(i++);
            int x = find(subsets, next.src);
            int y = find(subsets, next.dest);

            if (x != y) { // no forma ciclo
                result.add(next);
                union(subsets, x, y);
                e++;
            } else {
                discarded++; // forma ciclo
            }
        }

        int totalCost = 0;
        System.out.println("Aristas seleccionadas en el MST:");
        for (Edge ed : result) {
            System.out.println(ed.src + " - " + ed.dest + " \tCosto: " + ed.weight);
            totalCost += ed.weight;
        }
        System.out.println("Costo total del MST (Kruskal): " + totalCost);
        System.out.println("Aristas descartadas por ciclo: " + discarded);
    }

    public static void main(String[] args) {
        /* Grafo de ejemplo (mismo usado en Prim):
           0   1   2   3   4
        0 [0, 2, 0, 6, 0]
        1 [2, 0, 3, 8, 5]
        2 [0, 3, 0, 0, 7]
        3 [6, 8, 0, 0, 9]
        4 [0, 5, 7, 9, 0]
        */
        int V = 5;
        int[][] graph = {
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };

        // Convertir la matriz a lista de aristas
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            for (int j = i + 1; j < V; j++) {
                if (graph[i][j] != 0) {
                    edges.add(new Edge(i, j, graph[i][j]));
                }
            }
        }

        System.out.println("=== Algoritmo de Kruskal ===");
        kruskalMST(edges, V);

        // Comparación con Prim (del ejemplo anterior)
        System.out.println("\nComparación con Prim:");
        System.out.println("El MST de Prim tuvo un costo total de 16.");
        System.out.println("El MST de Kruskal también tiene costo 16.");
        System.out.println("➡️ Ambos algoritmos producen el mismo costo mínimo,");
        System.out.println("   aunque el orden de selección de aristas puede ser diferente.");
    }
}
