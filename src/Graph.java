import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/**
 * Implementação de um grafo de rotas entre cidades.
 *
 * Representação:
 * - Lista de adjacência usando Map<String, Map<String, Double>>
 *   vértice -> (vizinho -> peso)
 
 * Neste trabalho usamos NÃO-DIRECIONADO para representar
 * rotas de ida e volta entre cidades.
 */
public class Graph {

    private Map<String, Map<String, Double>> adj;
    private boolean directed;

    public Graph(boolean directed) {
        this.directed = directed;
        this.adj = new HashMap<>();
    }

    // --------------- Operações básicas ----------------

    /** Adiciona um vértice (cidade) se ainda não existir. */
    public void addVertex(String v) {
        adj.putIfAbsent(v, new HashMap<>());
    }

    /**
     * Adiciona uma aresta (rota) entre u e v com determinado peso (distância).
     * Se o grafo não for direcionado, adiciona a aresta nos dois sentidos.
     */
    public void addEdge(String u, String v, double weight) {
        addVertex(u);
        addVertex(v);

        adj.get(u).put(v, weight);
        if (!directed) {
            adj.get(v).put(u, weight);
        }
    }

    /** Remove uma aresta entre u e v (e também v-u se não-direcionado). */
    public void removeEdge(String u, String v) {
        if (adj.containsKey(u)) {
            adj.get(u).remove(v);
        }
        if (!directed && adj.containsKey(v)) {
            adj.get(v).remove(u);
        }
    }

    /** Remove um vértice e todas as arestas incidentes. */
    public void removeVertex(String v) {
        if (!adj.containsKey(v)) return;

        // Remove o próprio vértice
        adj.remove(v);

        // Remove v das listas de vizinhos dos outros
        for (String u : new ArrayList<>(adj.keySet())) {
            adj.get(u).remove(v);
        }
    }

    /** Exibe o grafo em formato textual. */
    public void show() {
        System.out.println("\n=== GRAFO ATUAL ===");
        if (adj.isEmpty()) {
            System.out.println("(vazio)");
        } else {
            for (Map.Entry<String, Map<String, Double>> entry : adj.entrySet()) {
                String u = entry.getKey();
                Map<String, Double> vizinhos = entry.getValue();

                if (vizinhos.isEmpty()) {
                    System.out.println(u + " -> (sem vizinhos)");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry<String, Double> e : vizinhos.entrySet()) {
                        sb.append(e.getKey())
                          .append("(")
                          .append(e.getValue())
                          .append("), ");
                    }
                    // Remove a última vírgula e espaço
                    if (sb.length() >= 2) {
                        sb.setLength(sb.length() - 2);
                    }
                    System.out.println(u + " -> " + sb.toString());
                }
            }
        }
        System.out.println("===================\n");
    }

    // --------------- BFS ----------------

    /**
     * Resultado da BFS: ordem de visita, níveis e pais.
     */
    public static class BFSResult {
        public List<String> order;
        public Map<String, Integer> level;
        public Map<String, String> parent;

        public BFSResult(List<String> order, Map<String, Integer> level, Map<String, String> parent) {
            this.order = order;
            this.level = level;
            this.parent = parent;
        }
    }

    /**
     * Busca em Largura (BFS) a partir de um vértice inicial.
     * Retorna ordem de visita, nível de cada vértice (número de arestas)
     * e o pai de cada vértice para reconstruir caminhos.
     */
    public BFSResult bfs(String start) {
        if (!adj.containsKey(start)) {
            throw new IllegalArgumentException("Vértice inicial não existe no grafo.");
        }

        Set<String> visited = new HashSet<>();
        Map<String, Integer> level = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        List<String> order = new ArrayList<>();

        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        level.put(start, 0);
        parent.put(start, null);
        queue.add(start);

        while (!queue.isEmpty()) {
            String u = queue.poll();
            order.add(u);

            for (String v : adj.get(u).keySet()) {
                if (!visited.contains(v)) {
                    visited.add(v);
                    level.put(v, level.get(u) + 1);
                    parent.put(v, u);
                    queue.add(v);
                }
            }
        }

        return new BFSResult(order, level, parent);
    }

    // --------------- Dijkstra ----------------

    /**
     * Resultado de Dijkstra: distâncias mínimas e pais.
     */
    public static class DijkstraResult {
        public Map<String, Double> dist;
        public Map<String, String> parent;

        public DijkstraResult(Map<String, Double> dist, Map<String, String> parent) {
            this.dist = dist;
            this.parent = parent;
        }
    }

    /**
     * Algoritmo de Dijkstra para menor caminho com pesos não-negativos.
     */
    public DijkstraResult dijkstra(String source) {
        if (!adj.containsKey(source)) {
            throw new IllegalArgumentException("Vértice de origem não existe no grafo.");
        }

        Map<String, Double> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();

        for (String v : adj.keySet()) {
            dist.put(v, Double.POSITIVE_INFINITY);
            parent.put(v, null);
        }
        dist.put(source, 0.0);

        // (distância, vértice)
        PriorityQueue<Map.Entry<String, Double>> pq =
                new PriorityQueue<>(Comparator.comparingDouble(Map.Entry::getValue));

        pq.add(new AbstractMap.SimpleEntry<>(source, 0.0));

        while (!pq.isEmpty()) {
            Map.Entry<String, Double> entry = pq.poll();
            String u = entry.getKey();
            double d_u = entry.getValue();

            if (d_u > dist.get(u)) continue;

            for (Map.Entry<String, Double> viz : adj.get(u).entrySet()) {
                String v = viz.getKey();
                double weight = viz.getValue();

                if (weight < 0) {
                    throw new IllegalArgumentException("Dijkstra não suporta pesos negativos.");
                }

                double newDist = dist.get(u) + weight;
                if (newDist < dist.get(v)) {
                    dist.put(v, newDist);
                    parent.put(v, u);
                    pq.add(new AbstractMap.SimpleEntry<>(v, newDist));
                }
            }
        }

        return new DijkstraResult(dist, parent);
    }

    /**
     * Menor caminho entre source e target usando Dijkstra.
     */
    public List<String> shortestPath(String source, String target) {
        DijkstraResult res = dijkstra(source);

        if (!res.dist.containsKey(target) ||
            res.dist.get(target) == Double.POSITIVE_INFINITY) {
            return null; // sem caminho
        }

        List<String> path = new ArrayList<>();
        String v = target;
        while (v != null) {
            path.add(v);
            v = res.parent.get(v);
        }
        Collections.reverse(path);
        return path;
    }

    public double distanceOfPath(String source, String target) {
        DijkstraResult res = dijkstra(source);
        return res.dist.getOrDefault(target, Double.POSITIVE_INFINITY);
    }
}