package taskscheduler.topo;

import java.util.*;

public class OriginalTaskOrderMapper {
    public static void printOrder(List<Integer> order) {
        System.out.println("Topological order of tasks:");
        for (int node : order) {
            System.out.print(node + " ");
        }
        System.out.println();
    }
}
