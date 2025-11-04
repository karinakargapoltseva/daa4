package taskscheduler.util;

import java.util.*;

public class Graph {
    public int n;
    public boolean directed;
    public List<Edge> edges = new ArrayList<>();
    public Map<Integer, List<Edge>> adj = new HashMap<>();

    public Graph(int n, boolean directed) {
        this.n = n;
        this.directed = directed;
        for (int i = 0; i < n; i++) adj.put(i, new ArrayList<>());
    }

    public void addEdge(int u, int v, int w) {
        Edge e = new Edge(u, v, w);
        edges.add(e);
        adj.get(u).add(e);
        if (!directed) adj.get(v).add(new Edge(v, u, w));
    }
}
