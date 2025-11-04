package taskscheduler.topo;

import taskscheduler.util.Graph;
import taskscheduler.util.Edge;
import java.util.*;

public class TopologicalSorter {
    public static List<Integer> topologicalSort(Graph g) {
        int[] indegree = new int[g.n];
        for (Edge e : g.edges) indegree[e.v]++;

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < g.n; i++) if (indegree[i] == 0) q.add(i);

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (Edge e : g.adj.get(u)) {
                indegree[e.v]--;
                if (indegree[e.v] == 0) q.add(e.v);
            }
        }

        if (order.size() != g.n) throw new RuntimeException("Graph has a cycle!");
        return order;
    }
}
