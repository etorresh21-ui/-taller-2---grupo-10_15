public class WarshallExample {
    public static void main(String[] args) {
        int V = 4; // Número de vértices
        int[][] reach = new int[V][V];

        // Matriz de adyacencia inicial
        // 0→1, 1→2, 2→0, 2→3
        reach[0][1] = 1;
        reach[1][2] = 1;
        reach[2][0] = 1;
        reach[2][3] = 1;

        // El algoritmo de Warshall para cerradura transitiva
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (reach[i][k] == 1 && reach[k][j] == 1) {
                        reach[i][j] = 1;
                    }
                }
            }
        }

        // Imprimir matriz de alcanzabilidad
        System.out.println("Matriz de alcanzabilidad:");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                System.out.print(reach[i][j] + " ");
            }
            System.out.println();
        }

        // Verificar si el grafo es fuertemente conexo
        boolean fuerte = true;
        for (int i = 0; i < V && fuerte; i++) {
            for (int j = 0; j < V; j++) {
                if (i != j && reach[i][j] == 0) {
                    fuerte = false;
                    break;
                }
            }
        }

        System.out.println("\n¿Es fuertemente conexo?: " + (fuerte ? "Sí" : "No"));
    }
}
