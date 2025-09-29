import java.util.Arrays;

public class PrimAlgorithm {

    // Número de vértices del grafo (puedes ajustarlo)
    static final int V = 5;

    // Función para encontrar el vértice con el valor mínimo de key[]
    static int minKey(int key[], boolean mstSet[]) {
        int min = Integer.MAX_VALUE, minIndex = -1;

        for (int v = 0; v < V; v++) {
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    // Imprimir el MST y el orden de selección de aristas
    static void primMST(int graph[][], int start) {
        int parent[] = new int[V];   // Almacena el MST
        int key[] = new int[V];      // Valores mínimos de arista
        boolean mstSet[] = new boolean[V]; // Conjunto de vértices en el MST

        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(mstSet, false);

        // Iniciar desde el vértice indicado
        key[start] = 0;
        parent[start] = -1; // Primer nodo no tiene padre

        System.out.println("Iniciando desde el vértice: " + start);
        System.out.println("Orden de selección de aristas:");

        for (int count = 0; count < V - 1; count++) {
            int u = minKey(key, mstSet);
            mstSet[u] = true;

            // Actualiza los valores de key y parent
            for (int v = 0; v < V; v++) {
                if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {
                    key[v] = graph[u][v];
                    parent[v] = u;
                }
            }
        }

        // Mostrar las aristas seleccionadas
        int totalCost = 0;
        for (int i = 0; i < V; i++) {
            if (parent[i] != -1) {
                System.out.println(parent[i] + " - " + i + " \tCosto: " + graph[i][parent[i]]);
                totalCost += graph[i][parent[i]];
            }
        }
        System.out.println("Costo total del MST: " + totalCost);
        System.out.println("--------------------------------------");
    }

    public static void main(String[] args) {
        /* Grafo de ejemplo (matriz de adyacencia)
           0   1   2   3   4
        0 [0, 2, 0, 6, 0]
        1 [2, 0, 3, 8, 5]
        2 [0, 3, 0, 0, 7]
        3 [6, 8, 0, 0, 9]
        4 [0, 5, 7, 9, 0]
        */
        int graph[][] = {
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };

        // Prueba iniciando desde el vértice 0
        primMST(graph, 0);

        // Prueba iniciando desde el vértice 2
        primMST(graph, 2);
    }
}
