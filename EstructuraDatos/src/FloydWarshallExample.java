
public class FloydWarshallExample {

    static final int INF = 999999; // Un valor grande para representar "infinito"

    public static void main(String[] args) {
        int V = 5; // Número de vértices
        int[][] dist = new int[V][V];
        int[][] next = new int[V][V]; // Para reconstruir caminos

        // Inicializar matrices
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i == j) dist[i][j] = 0;
                else dist[i][j] = INF;
                next[i][j] = -1;
            }
        }

        // Grafo dirigido con pesos
        // 0→1 (10), 0→4 (3), 1→2 (2), 1→4 (4),
        // 2→3 (9), 3→2 (7), 4→1 (1), 4→2 (8), 4→3 (2)
        addEdge(dist, next, 0, 1, 10);
        addEdge(dist, next, 0, 4, 3);
        addEdge(dist, next, 1, 2, 2);
        addEdge(dist, next, 1, 4, 4);
        addEdge(dist, next, 2, 3, 9);
        addEdge(dist, next, 3, 2, 7);
        addEdge(dist, next, 4, 1, 1);
        addEdge(dist, next, 4, 2, 8);
        addEdge(dist, next, 4, 3, 2);

        // Algoritmo de Floyd-Warshall
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k]; // Actualizar camino
                    }
                }
            }
        }

        // Mostrar matriz de distancias
        System.out.println("Matriz de distancias mínimas:");
        printMatrix(dist);

        // Mostrar el camino mínimo de 0 → 3
        System.out.println("\nCamino mínimo de 0 a 3:");
        if (dist[0][3] == INF) {
            System.out.println("No existe camino.");
        } else {
            System.out.println("Distancia = " + dist[0][3]);
            System.out.print("Camino: ");
            printPath(next, 0, 3);
            System.out.println();
        }
    }

    // Añade arista y registra el siguiente nodo
    private static void addEdge(int[][] dist, int[][] next, int u, int v, int peso) {
        dist[u][v] = peso;
        next[u][v] = v;
    }

    // Imprime matriz de distancias
    private static void printMatrix(int[][] m) {
        for (int[] fila : m) {
            for (int val : fila) {
                System.out.printf("%7s", (val == INF ? "INF" : val));
            }
            System.out.println();
        }
    }

    // Reconstrucción del camino
    private static void printPath(int[][] next, int u, int v) {
        if (next[u][v] == -1) {
            System.out.print("No hay camino");
            return;
        }
        System.out.print(u);
        while (u != v) {
            u = next[u][v];
            System.out.print(" → " + u);
        }
    }
}
