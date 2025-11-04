package taskscheduler.util;

import com.google.gson.*;
import java.io.FileReader;

public class GraphJson {
    public static Graph loadGraph(String path) {
        try {
            JsonObject obj = JsonParser.parseReader(new FileReader(path)).getAsJsonObject();
            boolean directed = obj.get("directed").getAsBoolean();
            int n = obj.get("n").getAsInt();
            Graph g = new Graph(n, directed);

            JsonArray edges = obj.getAsJsonArray("edges");
            for (JsonElement e : edges) {
                JsonObject edge = e.getAsJsonObject();
                int u = edge.get("u").getAsInt();
                int v = edge.get("v").getAsInt();
                int w = edge.get("w").getAsInt();
                g.addEdge(u, v, w);
            }
            return g;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
