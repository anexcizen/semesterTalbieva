import java.util.*;

public class Graph {
    private long time;
    private boolean flagNegativeCycle;
    private int iteration;
    private int verticles;
    private List<Edge> edges;
    private List<List<Edge>> depList;

    public int getVerticles() {
        return verticles;
    }

    public long getTime() {
        return time;
    }

    public boolean getFlagNegativeCycle() {
        return flagNegativeCycle;
    }

    public int getEdges() {
        return edges.size();
    }

    public int getIteration() {
        return iteration;
    }

    public Graph(int vershins) {
        this.verticles = vershins;
        this.edges = new ArrayList<>();
        this.depList = new ArrayList<>(vershins);
        for (int i = 0; i < vershins; i++) {
            depList.add(new ArrayList<>());
        }
    }

    public void addEdge(int from, int to, int weight) {
        Edge edge = new Edge(from, to, weight);
        edges.add(edge);
        depList.get(from).add(edge);
    }

    public void levitAlgorithm(int startVertex) {
        long startTime = System.nanoTime();

        int[] dist = new int[verticles];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[startVertex] = 0;

        byte[] state = new byte[verticles];

        Queue<Integer> M1 = new LinkedList<>();
        Deque<Integer> M2 = new ArrayDeque<>();

        M1.add(startVertex);
        state[startVertex] = 1;

        iteration = 0;
        flagNegativeCycle = false;

        while (!M1.isEmpty() || !M2.isEmpty()) {
            int u;
            if (!M2.isEmpty()) {
                u = M2.pollFirst();
            } else {
                u = M1.poll();
            }

            state[u] = 0;

            iteration++;
            if (iteration > verticles * edges.size() * 2) {
                flagNegativeCycle = true;
                break;
            }

            for (Edge edge : depList.get(u)) {
                int v = edge.to;
                int weight = edge.weight;

                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;

                    if (state[v] == 0) {
                        M2.addLast(v);
                        state[v] = 2;
                    }
                }
            }
        }
        if (!flagNegativeCycle) {
            for (Edge edge : edges) {
                if (dist[edge.from] != Integer.MAX_VALUE &&
                        dist[edge.from] + edge.weight < dist[edge.to]) {
                    flagNegativeCycle = true;
                    break;
                }
            }
        }

        time = System.nanoTime() - startTime;
    }

    public static Graph buildGraph(int v) {
        Graph graph = new Graph(v);
        Random random = new Random();
        int to;
        int weight;
        int from;

        for (int i = 0; i < v * 2; i++) {
            do {
                from = random.nextInt(v);
                to = random.nextInt(v);
            } while (from == to);

            weight = (i % 2 == 0) ? random.nextInt(100) + 1 : -random.nextInt(100) - 1;
            graph.addEdge(from, to, weight);
        }

        return graph;
    }

}
