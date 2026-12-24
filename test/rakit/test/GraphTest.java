package rakit.test;

import java.util.Arrays;
import java.util.Random;
import rakit.graph.Edge;
import rakit.graph.Graph;
import rakit.graph.ShortestPath;
import rakit.graph.SpanningTree;
import rakit.graph.Traversal;
import rakit.list.LinearList;

final class GraphTest {

    private GraphTest() {
    }

    static void run() {
        structure();
        traversal();
        cycles();
        shortestPath();
        spanningTree();
        randomShortestPaths();
        randomSpanningTrees();
    }

    private static void structure() {
        Graph<String> graph = Graph.undirected();
        graph.addEdge("A", "B", 3);
        Check.isTrue("simpul kembar ditolak", !graph.addVertex("A"));
        Check.equal("jumlah simpul", 2, graph.vertexCount());
        Check.equal("sisi tidak berarah dihitung sekali", 1, graph.edgeCount());
        Check.equal("tetangga dua arah", "[B-A(3.0)]", graph.edgesFrom("B").toString());
        Check.raises("simpul tidak dikenal", IllegalArgumentException.class, () -> graph.edgesFrom("Z"));
        Check.raises("bobot NaN", IllegalArgumentException.class,
                () -> graph.addEdge("A", "B", Double.NaN));

        Graph<String> directed = Graph.directed();
        directed.addEdge("A", "B");
        Check.isTrue("sisi berarah satu arah", directed.edgesFrom("B").isEmpty());
    }

    private static void traversal() {
        Graph<Integer> graph = Graph.undirected();
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);
        graph.addVertex(6);
        Check.equal("BFS", "[1, 2, 3, 4, 5]", Traversal.bfs(graph, 1).toString());
        Check.equal("DFS", "[1, 2, 4, 3, 5]", Traversal.dfs(graph, 1).toString());
        Check.equal("simpul terpencil", "[6]", Traversal.bfs(graph, 6).toString());

        Graph<String> courses = Graph.directed();
        courses.addEdge("dasar", "struktur data");
        courses.addEdge("struktur data", "algoritma");
        courses.addEdge("dasar", "algoritma");
        Check.equal("urutan topologis", "[dasar, struktur data, algoritma]",
                Traversal.topologicalOrder(courses).toString());
        Check.raises("topologis graf tak berarah", IllegalArgumentException.class,
                () -> Traversal.topologicalOrder(graph));
        courses.addEdge("algoritma", "dasar");
        Check.raises("topologis bersiklus", IllegalArgumentException.class,
                () -> Traversal.topologicalOrder(courses));
    }

    private static void cycles() {
        cycle("pohon tak berarah", false, Graph.undirected(), 1, 2, 2, 3);
        cycle("segitiga tak berarah", true, Graph.undirected(), 1, 2, 2, 3, 3, 1);
        cycle("sisi ganda tak berarah", true, Graph.undirected(), 1, 2, 1, 2);
        cycle("self-loop tak berarah", true, Graph.undirected(), 1, 1);
        cycle("berlian berarah", false, Graph.directed(), 1, 2, 1, 3, 2, 4, 3, 4);
        cycle("putaran berarah", true, Graph.directed(), 1, 2, 2, 3, 3, 1);
        cycle("self-loop berarah", true, Graph.directed(), 1, 1);
        cycle("graf kosong", false, Graph.directed());
    }

    private static void cycle(String name, boolean expected, Graph<Integer> graph, int... pairs) {
        for (int i = 0; i < pairs.length; i += 2) {
            graph.addEdge(pairs[i], pairs[i + 1]);
        }
        Check.equal("siklus: " + name, expected, Traversal.hasCycle(graph));
    }

    private static void shortestPath() {
        Graph<String> graph = Graph.directed();
        graph.addEdge("A", "B", 4);
        graph.addEdge("A", "C", 1);
        graph.addEdge("C", "B", 2);
        graph.addEdge("B", "D", 5);
        graph.addVertex("E");
        ShortestPath<String> path = new ShortestPath<>(graph, "A");
        Check.equal("jarak lewat jalan memutar", 3.0, path.distanceTo("B"));
        Check.equal("jalur", "[A, C, B, D]", path.pathTo("D").toString());
        Check.equal("jalur ke diri sendiri", "[A]", path.pathTo("A").toString());
        Check.isTrue("tidak terjangkau", !path.canReach("E") && path.pathTo("E").isEmpty());
        graph.addEdge("D", "E", -1);
        Check.raises("bobot negatif", IllegalArgumentException.class,
                () -> new ShortestPath<>(graph, "A"));
    }

    private static void spanningTree() {
        Graph<String> graph = Graph.undirected();
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("A", "C", 3);
        Check.equal("Kruskal", 3.0, SpanningTree.kruskal(graph).totalWeight());
        Check.equal("Prim", 3.0, SpanningTree.prim(graph).totalWeight());
        graph.addEdge("X", "Y", 7);
        Check.equal("hutan Kruskal", 10.0, SpanningTree.kruskal(graph).totalWeight());
        Check.equal("hutan Prim", 10.0, SpanningTree.prim(graph).totalWeight());
        Check.isTrue("graf terputus terdeteksi", !SpanningTree.kruskal(graph).connected());
        Check.raises("MST graf berarah", IllegalArgumentException.class,
                () -> SpanningTree.kruskal(Graph.directed()));
    }

    /** Dijkstra dibandingkan dengan Floyd-Warshall, algoritma yang berbeda sama sekali. */
    private static void randomShortestPaths() {
        Random random = new Random(31);
        for (int round = 0; round < 60; round++) {
            int n = 2 + random.nextInt(12);
            boolean directed = random.nextBoolean();
            Graph<Integer> graph = directed ? Graph.directed() : Graph.undirected();
            double[][] distance = new double[n][n];
            for (int i = 0; i < n; i++) {
                graph.addVertex(i);
                Arrays.fill(distance[i], Double.POSITIVE_INFINITY);
                distance[i][i] = 0;
            }
            for (int e = random.nextInt(n * 3); e > 0; e--) {
                int a = random.nextInt(n);
                int b = random.nextInt(n);
                int weight = random.nextInt(20);
                graph.addEdge(a, b, weight);
                distance[a][b] = Math.min(distance[a][b], weight);
                if (!directed) {
                    distance[b][a] = Math.min(distance[b][a], weight);
                }
            }
            double[][] direct = new double[n][];
            Arrays.setAll(direct, i -> distance[i].clone());
            for (int k = 0; k < n; k++) {
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        distance[i][j] = Math.min(distance[i][j], distance[i][k] + distance[k][j]);
                    }
                }
            }
            boolean same = true;
            for (int i = 0; i < n; i++) {
                ShortestPath<Integer> path = new ShortestPath<>(graph, i);
                for (int j = 0; j < n; j++) {
                    same = same && path.distanceTo(j) == distance[i][j]
                            && (!path.canReach(j) || length(path.pathTo(j), direct) == distance[i][j]);
                }
            }
            Check.isTrue("Dijkstra = Floyd-Warshall, graf acak ke-" + round, same);
        }
    }

    private static double length(LinearList<Integer> path, double[][] direct) {
        double total = 0;
        for (int i = 1; i < path.size(); i++) {
            total += direct[path.get(i - 1)][path.get(i)];
        }
        return total;
    }

    /** MST dibandingkan dengan mencoba semua kemungkinan himpunan sisi. */
    private static void randomSpanningTrees() {
        Random random = new Random(37);
        for (int round = 0; round < 60; round++) {
            int n = 2 + random.nextInt(4);
            Graph<Integer> graph = Graph.undirected();
            for (int i = 0; i < n; i++) {
                graph.addVertex(i);
                if (i > 0) {
                    graph.addEdge(i, random.nextInt(i), random.nextInt(10)); // pasti terhubung
                }
            }
            for (int e = random.nextInt(6); e > 0; e--) {
                graph.addEdge(random.nextInt(n), random.nextInt(n), random.nextInt(10));
            }
            double best = bruteForce(graph);
            SpanningTree<Integer> kruskal = SpanningTree.kruskal(graph);
            SpanningTree<Integer> prim = SpanningTree.prim(graph);
            Check.isTrue("MST minimum, graf acak ke-" + round,
                    kruskal.totalWeight() == best && prim.totalWeight() == best
                            && kruskal.connected() && prim.connected()
                            && kruskal.edges().size() == n - 1 && prim.edges().size() == n - 1);
        }
    }

    private static double bruteForce(Graph<Integer> graph) {
        LinearList<Edge<Integer>> edges = graph.edges();
        double best = Double.POSITIVE_INFINITY;
        for (int mask = 0; mask < 1 << edges.size(); mask++) {
            Graph<Integer> candidate = Graph.undirected();
            for (int vertex : graph.vertices()) {
                candidate.addVertex(vertex);
            }
            double total = 0;
            int index = 0;
            for (Edge<Integer> edge : edges) {
                if ((mask >> index++ & 1) == 1) {
                    candidate.addEdge(edge.from(), edge.to(), edge.weight());
                    total += edge.weight();
                }
            }
            if (total < best && Traversal.bfs(candidate, 0).size() == graph.vertexCount()) {
                best = total;
            }
        }
        return best;
    }
}
