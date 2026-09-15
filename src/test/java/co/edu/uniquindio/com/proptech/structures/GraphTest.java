package co.edu.uniquindio.com.proptech.structures;

import co.edu.uniquindio.com.proptech.structures.graph.Graph;
import co.edu.uniquindio.com.proptech.structures.graph.GraphNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GraphTest {
    @Test
    void managesBidirectionalEdgesAndCleansUpWhenANodeIsRemoved() {
        Graph<String> graph = new Graph<>();
        graph.addNode(new GraphNode<>("a", "Alpha"));
        graph.addNode(new GraphNode<>("b", "Beta"));
        graph.addNode(new GraphNode<>("c", "Gamma"));
        graph.addEdge("a", "b", 2.5);
        graph.addEdge("a", "b", 1.5);
        graph.addDirectedEdge("c", "a", 4.0);

        assertEquals(4.0, graph.getEdgeWeight("a", "b"));
        assertEquals(4.0, graph.getEdgeWeight("b", "a"));
        assertEquals(2, graph.getIncomingEdges("a").size());
        graph.removeNode("a");
        assertFalse(graph.containsNode("a"));
        assertEquals(0.0, graph.getEdgeWeight("b", "a"));
        assertEquals(0.0, graph.getEdgeWeight("c", "a"));
    }
}
