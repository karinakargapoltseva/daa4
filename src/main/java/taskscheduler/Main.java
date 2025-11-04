package taskscheduler;

import taskscheduler.topo.*;
import taskscheduler.util.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Graph g = GraphJson.loadGraph("data/graph1.json");
        try {
            List<Integer> order = TopologicalSorter.topologicalSort(g);
            OriginalTaskOrderMapper.printOrder(order);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
