import java.util.*;

public class RedComputadoras {

    static final int N = 6; // Número de computadoras/nodos
    static List<List<Integer>> grafo = new ArrayList<>();

    public static void main(String[] args) {
        // Inicializar lista de adyacencia
        try (Scanner sc = new Scanner(System.in)) {
            // Inicializar lista de adyacencia
            for (int i = 0; i < N; i++) grafo.add(new ArrayList<>());
            
            // Conexiones iniciales de ejemplo (opcional)
            agregarConexion(0, 1);
            agregarConexion(0, 2);
            agregarConexion(1, 3);
            agregarConexion(2, 4);
            agregarConexion(3, 5);
            
            int opcion;
            do {
                System.out.println("\n--- RED DE COMPUTADORAS ---");
                System.out.println("1. Agregar conexión");
                System.out.println("2. Verificar comunicación entre dos nodos");
                System.out.println("3. Camino más corto (en número de saltos)");
                System.out.println("4. Mostrar lista de adyacencia");
                System.out.println("0. Salir");
                System.out.print("Elige una opción: ");
                opcion = sc.nextInt();
                
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Nodo origen (0-5): ");
                        int u = sc.nextInt();
                        System.out.print("Nodo destino (0-5): ");
                        int v = sc.nextInt();
                        agregarConexion(u, v);
                    }
                    case 2 -> {
                        System.out.print("Nodo origen (0-5): ");
                        int u = sc.nextInt();
                        System.out.print("Nodo destino (0-5): ");
                        int v = sc.nextInt();
                        boolean puede = puedeComunicarse(u, v);
                        System.out.println("¿Puede comunicarse " + u + " con " + v + "? " + (puede ? "Sí" : "No"));
                    }
                    case 3 -> {
                        System.out.print("Nodo origen (0-5): ");
                        int u = sc.nextInt();
                        System.out.print("Nodo destino (0-5): ");
                        int v = sc.nextInt();
                        List<Integer> camino = caminoMasCorto(u, v);
                        if (camino.isEmpty()) {
                            System.out.println("No hay camino entre " + u + " y " + v);
                        } else {
                            System.out.println("Camino más corto (" + (camino.size() - 1) + " saltos): " + camino);
                        }
                    }
                    case 4 -> mostrarGrafo();
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción inválida.");
                }
            } while (opcion != 0);
        }
    }

    // ------------------- FUNCIONES PRINCIPALES -------------------

    // Agregar conexión (no dirigido)
    public static void agregarConexion(int u, int v) {
        if (!grafo.get(u).contains(v)) grafo.get(u).add(v);
        if (!grafo.get(v).contains(u)) grafo.get(v).add(u);
        System.out.println("Conexión agregada entre " + u + " y " + v);
    }

    // Verificar si existe comunicación entre dos nodos usando BFS
    public static boolean puedeComunicarse(int origen, int destino) {
        boolean[] visitado = new boolean[N];
        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == destino) return true;
            for (int vecino : grafo.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        return false;
    }

    // Camino más corto en número de saltos usando BFS
    public static List<Integer> caminoMasCorto(int origen, int destino) {
        boolean[] visitado = new boolean[N];
        int[] padre = new int[N];
        Arrays.fill(padre, -1);

        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == destino) break;
            for (int vecino : grafo.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    padre[vecino] = actual;
                    cola.add(vecino);
                }
            }
        }

        // Reconstruir el camino
        List<Integer> camino = new ArrayList<>();
        if (!visitado[destino]) return camino; // vacío si no hay camino

        for (int v = destino; v != -1; v = padre[v]) camino.add(v);
        Collections.reverse(camino);
        return camino;
    }

    // Mostrar la lista de adyacencia
    public static void mostrarGrafo() {
        System.out.println("\nLista de adyacencia:");
        for (int i = 0; i < N; i++) {
            System.out.println(i + " -> " + grafo.get(i));
        }
    }
}
