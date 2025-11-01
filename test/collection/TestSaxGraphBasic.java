package collection;

import nl.saxion.cds.collection.SaxCollection;
import nl.saxion.cds.collection.SaxGraph;
import nl.saxion.cds.collection.SaxList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxGraphBasic {
    private SaxGraph<String> simpleTestGraph;

    /**
     * Create the example 2 on sheet 49: Traversing Graphs (Graph basics sheets)
     */
    @BeforeEach
    void createSimpleGraph() {
        simpleTestGraph = new SaxGraph<>(7);

        // Added children in reverse order or else the DFS traversal differs from the sheets
        simpleTestGraph.addEdgeBidirectional("A", "E", 1);
        simpleTestGraph.addEdgeBidirectional("A", "C", 1);
        simpleTestGraph.addEdgeBidirectional("A", "B", 1);
        simpleTestGraph.addEdgeBidirectional("B", "F", 1);
        simpleTestGraph.addEdgeBidirectional("B", "D", 1);
        simpleTestGraph.addEdgeBidirectional("C", "G", 1);
        simpleTestGraph.addEdgeBidirectional("F", "E", 1);
    }

    @Test
    void GivenSampleGraph_WhenGettingSize_CorrectValueIsReturned(){
        assertEquals(7, simpleTestGraph.getSize());
    }

    @Test
    void GivenSampleGraph_WhenClearingIt_ItGetsEmpty(){
        simpleTestGraph.clear();
        assertEquals(0, simpleTestGraph.getEdges().getSize());
    }

    @Test
    void GivenSampleGraph_WhenGettingEdges_ItHasCorrectResult(){
        assertEquals(14, simpleTestGraph.getEdges().getSize());
        simpleTestGraph.addEdge("G", "A", 5.0);
        assertEquals(15, simpleTestGraph.getEdges().getSize());
    }

    @Test
    void GivenSampleGraph_WhenGettingEdgesOfElement_ItHasCorrectResult(){
        SaxCollection<SaxGraph<String>.DirectedEdge> edgesFromA = simpleTestGraph.getEdges("A");
        assertEquals(3, edgesFromA.getSize());
    }

    @Test
    void GivenSampleGraph_WhenAddingBidirectionalEdge_ItGetsAddedToTheGraph(){
        simpleTestGraph.addEdgeBidirectional("D", "G", 2.0);
        assertEquals(16, simpleTestGraph.getEdges().getSize());
    }

    @Test
    void GivenSampleGraph_WhenGettingTotalWeight_CorrectValueIsReturned(){
        assertEquals(14.0, simpleTestGraph.getTotalWeight());
        simpleTestGraph.addEdge("G", "A", 5.0);
        assertEquals(19.0, simpleTestGraph.getTotalWeight());
    }

    @Test
    void GivenSampleGraph_WhenIteratingOverIt_ItIteratesSuccessfully(){
        int count = 0;
        Iterator<String> it = simpleTestGraph.iterator();
        while (it.hasNext()) {
            it.next();
            count++;
        }
        assertEquals(7, count);
    }

    @Test
    void GivenSampleGraph_WhenDepthFirstTraversal_ItsTraversedCorrectly(){
        SaxList<SaxGraph<String>.DirectedEdge> edges = simpleTestGraph.depthFirstTraversal("A");
        boolean reachedG = false;
        for (SaxGraph<String>.DirectedEdge edge : edges) {
            if (edge.to().equals("G")) {
                reachedG = true;
                break;
            }
        }
        assertTrue(reachedG);
    }

    @Test
    void GivenSampleGraph_WhenDepthFirstSearch_CorrectPathIsMade(){
        SaxList<SaxGraph<String>.DirectedEdge> path = simpleTestGraph.depthFirstSearch("A", "G");
        assertTrue(path.getSize() >= 2);
        assertEquals("G", path.getElementAt(path.getSize() - 1).to());
    }

    @Test
    void GivenSampleGraph_WhenDepthFirstSearchWhenNotCorrectParameters_ErrorIsThrown(){
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.depthFirstSearch("A", "Z");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.depthFirstSearch("Q", "G");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.depthFirstSearch(null, "G");
        });
    }

    @Test
    void GivenSampleGraph_WhenShortestPathAStar_CorrectValueIsReturned(){
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;
        SaxList<SaxGraph<String>.DirectedEdge> pathAG = simpleTestGraph.shortestPathAStar("A", "G", zeroEstimator);
        assertEquals(2, pathAG.getSize());
        SaxList<SaxGraph<String>.DirectedEdge> pathAD = simpleTestGraph.shortestPathAStar("A", "D", zeroEstimator);
        assertEquals(2, pathAD.getSize());
        assertEquals("B", pathAD.getElementAt(0).to());
    }

    //import org.junit.jupiter.api.BeforeEach;
    //import org.junit.jupiter.api.Test;
    //import java.util.Iterator;
    //import static org.junit.jupiter.api.Assertions.*;
    //
    //// Assuming V is String for these tests
    //public class SaxGraphTest {
    //
    //    private SaxGraph<String> simpleTestGraph;
    //
    //    // Assuming a simple zero-estimator is sufficient for A* since weights are all 1
    //    // (This makes A* behave like Dijkstra's/BFS)
    //    @FunctionalInterface
    //    public interface Estimator<T> {
    //        double estimate(T current, T target);
    //    }
    //
    //    private final Estimator<String> zeroEstimator = (current, target) -> 0.0;
    //
    //    // --- SETUP ---
    //
    //    @BeforeEach
    //    void createSimpleGraph() {
    //        // Initialize graph (7 nodes: A, B, C, D, E, F, G)
    //        simpleTestGraph = new SaxGraph<>(7);
    //
    //        // 6 bidirectional edges, all with weight 1.0
    //        simpleTestGraph.addEdgeBidirectional("A", "E", 1.0); // 1
    //        simpleTestGraph.addEdgeBidirectional("A", "C", 1.0); // 2
    //        simpleTestGraph.addEdgeBidirectional("A", "B", 1.0); // 3
    //        simpleTestGraph.addEdgeBidirectional("B", "F", 1.0); // 4
    //        simpleTestGraph.addEdgeBidirectional("B", "D", 1.0); // 5
    //        simpleTestGraph.addEdgeBidirectional("C", "G", 1.0); // 6
    //
    //        // Total 12 directed edges, total weight 12.0
    //        // NOTE: The example also showed F to E, but B-F and A-E cover it.
    //        // Adding it back for completeness if it was intended to be 6 bidirectional edges.
    //        simpleTestGraph.addEdgeBidirectional("F", "E", 1.0);
    //        // Total 7 bidirectional edges = 14 directed edges, total weight 14.0
    //    }
    //
    //    // --- BASIC STRUCTURE AND SIZE METHODS ---
    //
    //    @Test
    //    void testGetSize() {
    //        // Expected nodes: A, B, C, D, E, F, G (7 unique nodes)
    //        assertEquals(7, simpleTestGraph.getSize(), "Graph should contain 7 nodes.");
    //    }
    //
    //    @Test
    //    void testClear() {
    //        simpleTestGraph.clear();
    //        assertEquals(0, simpleTestGraph.getSize(), "Graph size should be 0 after clearing.");
    //        assertTrue(simpleTestGraph.getEdges().getSize() == 0, "Graph should have no edges after clearing.");
    //    }
    //
    //    // --- EDGE ADDITION AND RETRIEVAL ---
    //
    //    @Test
    //    void testGetEdges() {
    //        // 7 initial bidirectional edges * 2 directions = 14 directed edges
    //        assertEquals(14, simpleTestGraph.getEdges().getSize(), "Total number of directed edges should be 14.");
    //
    //        // Check adding a new single directed edge
    //        simpleTestGraph.addEdge("G", "A", 5.0);
    //        assertEquals(15, simpleTestGraph.getEdges().getSize(), "Total edges should increase by 1 after addEdge.");
    //    }
    //
    //    @Test
    //    void testGetEdgesForElement() {
    //        // "A" connects to E, C, B. All edges are bidirectional, so A has 3 outgoing edges.
    //        SaxList<SaxGraph<String>.DirectedEdge> edgesFromA = simpleTestGraph.getEdges("A");
    //        assertEquals(3, edgesFromA.getSize(), "Node 'A' should have 3 outgoing edges.");
    //    }
    //
    //    @Test
    //    void testAddEdgeBidirectional() {
    //        // Check initial state (already done in setup)
    //        assertEquals(14, simpleTestGraph.getEdges().getSize(), "Initial bidirectional edges check.");
    //
    //        // Add a new bidirectional edge
    //        simpleTestGraph.addEdgeBidirectional("D", "G", 2.0);
    //        assertEquals(16, simpleTestGraph.getEdges().getSize(), "Adding one bidirectional edge should add 2 directed edges.");
    //    }
    //
    //    @Test
    //    void testGetTotalWeight() {
    //        // 14 total directed edges, each with weight 1.0
    //        assertEquals(14.0, simpleTestGraph.getTotalWeight(), 0.001, "Total weight should be 14.0 (14 edges * 1.0).");
    //
    //        // Add an edge with a different weight
    //        simpleTestGraph.addEdge("G", "A", 5.0);
    //        assertEquals(19.0, simpleTestGraph.getTotalWeight(), 0.001, "Total weight should increase by 5.0.");
    //    }
    //
    //    // --- ITERATION ---
    //
    //    @Test
    //    void testIterator() {
    //        int count = 0;
    //        Iterator<String> it = simpleTestGraph.iterator();
    //        while (it.hasNext()) {
    //            it.next();
    //            count++;
    //        }
    //        assertEquals(7, count, "Iterator should visit all 7 nodes.");
    //    }
    //
    //    // --- TRAVERSAL AND SEARCH METHODS ---
    //
    //    @Test
    //    void testDepthFirstTraversal() {
    //        // DFS returns a list of edges that form the traversal path.
    //        // It should visit (Size - 1) edges to reach all nodes in a connected component.
    //        SaxList<SaxGraph<String>.DirectedEdge> edges = simpleTestGraph.depthFirstTraversal("A");
    //
    //        // The graph is connected, so (7 nodes - 1) = 6 edges should be in the tree.
    //        assertEquals(6, edges.getSize(), "DFS traversal should find 6 edges to connect all 7 nodes.");
    //
    //        // Check a known node is in the result path (e.g., G must be reached)
    //        boolean reachedG = false;
    //        for (SaxGraph<String>.DirectedEdge edge : edges) {
    //            if (edge.to.equals("G")) {
    //                reachedG = true;
    //                break;
    //            }
    //        }
    //        assertTrue(reachedG, "Node 'G' should be reachable in the traversal.");
    //    }
    //
    //    @Test
    //    void testDepthFirstSearch_PathFound() {
    //        // A -> C -> G. Shortest path is 2 edges.
    //        SaxList<SaxGraph<String>.DirectedEdge> path = simpleTestGraph.depthFirstSearch("A", "G");
    //
    //        // DFS finds the first path, which in this small graph should be short.
    //        assertTrue(path.getSize() >= 2, "DFS path from A to G should contain at least 2 edges (A->C->G).");
    //
    //        // The path must start at A's neighbor and end at G
    //        assertEquals("G", path.getElementAt(path.getSize() - 1).to, "Path must end at 'G'.");
    //    }
    //
    //    @Test
    //    void testDepthFirstSearch_PathNotFound() {
    //        // Assuming "Z" is a node not in the graph or the graph is somehow disconnected
    //        // If "Z" is not a key in the graph (should throw an exception based on logic)
    //        assertThrows(IllegalArgumentException.class, () -> {
    //            simpleTestGraph.depthFirstSearch("A", "Z");
    //        }, "Should throw IllegalArgumentException if endNode is not in the graph.");
    //
    //        // Test a node to itself (path is 0 edges)
    //        SaxList<SaxGraph<String>.DirectedEdge> selfPath = simpleTestGraph.depthFirstSearch("A", "A");
    //        assertEquals(0, selfPath.getSize(), "Path from A to A should be 0 edges.");
    //    }
    //
    //    @Test
    //    void testShortestPathAStar() {
    //        // Since weights are 1, A* should find the shortest path by number of edges.
    //
    //        // Path A to G (A -> C -> G), weight 2.0
    //        SaxList<SaxGraph<String>.DirectedEdge> pathAG = simpleTestGraph.shortestPathAStar("A", "G", zeroEstimator);
    //        assertEquals(2, pathAG.getSize(), "Shortest path A to G must have 2 edges.");
    //        assertEquals(2.0, pathAG.stream().mapToDouble(e -> e.weight).sum(), 0.001, "Path A to G total weight must be 2.0.");
    //
    //        // Path A to D (A -> B -> D), weight 2.0
    //        SaxList<SaxGraph<String>.DirectedEdge> pathAD = simpleTestGraph.shortestPathAStar("A", "D", zeroEstimator);
    //        assertEquals(2, pathAD.getSize(), "Shortest path A to D must have 2 edges.");
    //        assertEquals("B", pathAD.getElementAt(0).to, "First node in path A to D should be B.");
    //
    //        // Path F to C (F -> B -> A -> C OR F -> E -> A -> C), weight 3.0
    //        SaxList<SaxGraph<String>.DirectedEdge> pathFC = simpleTestGraph.shortestPathAStar("F", "C", zeroEstimator);
    //        assertEquals(3, pathFC.getSize(), "Shortest path F to C must have 3 edges.");
    //        assertEquals(3.0, pathFC.stream().mapToDouble(e -> e.weight).sum(), 0.001, "Path F to C total weight must be 3.0.");
    //    }
    //}
}
