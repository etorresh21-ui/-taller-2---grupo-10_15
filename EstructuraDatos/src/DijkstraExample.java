import java.util.*;

public class DijkstraExample {

    static class Edge {
        int destino, peso;
        Edge(int d, int p) { destino = d; peso = p; }
    }

     static void dijkstra(List<List<Edge>> grafo, int origen) {
        int V = grafo.size();
        int[] dist = new int[V];         // Distancia mínima desde el origen
        int[] padre = new int[V];        // Para reconstruir el camino
        boolean[] visitado = new boolean[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(padre, -1);

        dist[origen] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{origen, 0});

        while (!pq.isEmpty()) {
            int[] actual = pq.poll();
            int u = actual[0];

            if (visitado[u]) continue;
            visitado[u] = true;

            for (Edge arista : grafo.get(u)) {
                int v = arista.destino;
                int peso = arista.peso;

                if (!visitado[v] && dist[u] + peso < dist[v]) {
                    dist[v] = dist[u] + peso;
                    padre[v] = u;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }

        // Mostrar resultados
        System.out.println("Distancias más cortas desde el vértice " + origen + ":");
        for (int i = 0; i < V; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println(origen + " → " + i + " : No alcanzable");
            } else {
                System.out.print(origen + " → " + i + " : Distancia = " + dist[i]);
                System.out.print(" | Camino: ");
                imprimirCamino(padre, i);
                System.out.println();
            }
        }
    }

    private static void imprimirCamino(int[] padre, int v) {
        if (v == -1) return;
        List<Integer> camino = new ArrayList<>();
        for (int actual = v; actual != -1; actual = padre[actual])
            camino.add(actual);
        Collections.reverse(camino);
        for (int i = 0; i < camino.size(); i++) {
            System.out.print(camino.get(i));
            if (i < camino.size() - 1) System.out.print(" → ");
        }
    }

    public static void main(String[] args) {
        int V = 5;
        List<List<Edge>> grafo = new ArrayList<>();
        for (int i = 0; i < V; i++) grafo.add(new ArrayList<>());

        // Grafo dirigido con pesos
        // 0→1 (10), 0→4 (3), 1→2 (2), 1→4 (4),
        // 2→3 (9), 3→2 (7), 4→1 (1), 4→2 (8), 4→3 (2)
        grafo.get(0).add(new Edge(1, 10));
        grafo.get(0).add(new Edge(4, 3));
        grafo.get(1).add(new Edge(2, 2));
        grafo.get(1).add(new Edge(4, 4));
        grafo.get(2).add(new Edge(3, 9));
        grafo.get(3).add(new Edge(2, 7));
        grafo.get(4).add(new Edge(1, 1));
        grafo.get(4).add(new Edge(2, 8));
        grafo.get(4).add(new Edge(3, 2));

        dijkstra(grafo, 0);
    }
}

