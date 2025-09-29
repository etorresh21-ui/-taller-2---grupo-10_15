import java.util.*;

public class ShortestPathBFS {

    // Método que realiza BFS y reconstruye el camino más corto
    public static List<Integer> shortestPath(List<List<Integer>> graph, int origen, int destino) {
        int n = graph.size();
        boolean[] visitado = new boolean[n];
        int[] padre = new int[n];   // Para reconstruir el camino
        Arrays.fill(padre, -1);

        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            if (actual == destino) break; // Encontrado

            for (int vecino : graph.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    padre[vecino] = actual;
                    cola.add(vecino);
                }
            }
        }

        // Reconstruir el camino desde destino hacia origen
        List<Integer> camino = new ArrayList<>();
        if (!visitado[destino]) return camino; // No hay camino

        for (int v = destino; v != -1; v = padre[v])
            camino.add(v);

        Collections.reverse(camino);
        return camino;
    }

    public static void main(String[] args) {
        int V = 6; // número de vértices
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) graph.add(new ArrayList<>());

        // Grafo de ejemplo: 0–1, 0–2, 1–3, 2–3, 3–4, 4–5
        graph.get(0).addAll(Arrays.asList(1, 2));
        graph.get(1).add(3);
        graph.get(2).add(3);
        graph.get(3).add(4);
        graph.get(4).add(5);

        int origen = 0;
        int destino = 5;

        List<Integer> camino = shortestPath(graph, origen, destino);

        if (camino.isEmpty()) {
            System.out.println("No existe un camino entre " + origen + " y " + destino);
        } else {
            System.out.print("Camino más corto → ");
            for (int i = 0; i < camino.size(); i++) {
                System.out.print(camino.get(i));
                if (i < camino.size() - 1) System.out.print(" → ");
            }
            System.out.println();
        }
    }
}
