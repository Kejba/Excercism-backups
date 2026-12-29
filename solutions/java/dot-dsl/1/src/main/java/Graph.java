import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class Graph {
    private Map<String, Node> nodes;
    private List<Edge> edges;
    private Map<String, String> attributes;
    
    public Graph() {
        this.nodes = new HashMap<String, Node>();
        this.edges = new ArrayList<Edge>();
        this.attributes = Map.of();
    }

    public Graph(Map<String, String> attributes) {
        this.nodes = new HashMap<String, Node>();
        this.edges = new ArrayList<Edge>();
        this.attributes = Map.copyOf(attributes);
    }

    public Collection<Node> getNodes() {
        return Collections.unmodifiableCollection(nodes.values());
    }

    public Collection<Edge> getEdges() {
        return Collections.unmodifiableCollection(edges);
    }

    public Graph node(String name) {
        Node node = new Node(name);
        nodes.put(name, node);
        return this;
    }

    public Graph node(String name, Map<String, String> attributes) {
        Node node = new Node(name, attributes);
        nodes.put(name, node);
        return this;
    }

    public Graph edge(String start, String end) {
        Edge edge = new Edge(start, end);
        edges.add(edge);
        return this;
    }

    public Graph edge(String start, String end, Map<String, String> attributes) {
        Edge edge = new Edge(start, end, attributes);
        edges.add(edge);
        return this;
    }

    public Map<String, String> getAttributes() {
        return Collections.unmodifiableMap(attributes);
    }
}
