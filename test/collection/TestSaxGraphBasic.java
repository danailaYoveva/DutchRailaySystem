package collection;

import nl.saxion.cds.collection.City;
import nl.saxion.cds.collection.SaxCollection;
import nl.saxion.cds.collection.SaxGraph;
import nl.saxion.cds.collection.SaxList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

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
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.addEdge(null, "A", 6.0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.addEdge("G", null, 6.0);
        });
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
    void GivenSampleGraph_WhenIncorrectDepthFirstTraversal_ErrorIsThrown(){
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.depthFirstTraversal(null);
        });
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

    @Test
    void GivenSampleGraph_WhenIncorrectShortestPathAStar_ErrorIsThrown(){
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.shortestPathAStar(null, "D", zeroEstimator);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.shortestPathAStar("A", null, zeroEstimator);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            simpleTestGraph.shortestPathAStar("A", "D", null);
        });
    }

    @Test
    void GivenSampleCities_WhenEstimator_ItCalculatesCorrectly(){
        SaxGraph.Estimator<City> manhattanEstimator = (current, target) -> Math.abs(current.getX() - target.getX()) + Math.abs(current.getY() - target.getY());
        City cityA = new City("A", 1, 1);
        City cityB = new City("B", 4, 5);
        double result = manhattanEstimator.estimate(cityA, cityB);
        assertEquals(7.0, result);
    }

    @Test
    void GivenSampleEdges_WhenMakingDirectedEdge_ItReturnsEverythingCorrectly(){
        SaxList<SaxGraph<String>.DirectedEdge> list = simpleTestGraph.getEdges();
        assertEquals("F", list.getElementAt(0).from());
        assertEquals("B", list.getElementAt(0).to());
        assertEquals(1, list.getElementAt(0).weight());
        assertEquals("F - B, weight 1.0", list.getElementAt(0).toString());
    }

    @Test
    void GivenSampleGraph_WhenToString_ContainsAllNodes(){
        String s = simpleTestGraph.toString();
        assertTrue(s.contains("A"));
        assertTrue(s.contains("B"));
        assertTrue(s.contains("C"));
        assertTrue(s.contains("D"));
        assertTrue(s.contains("E"));
        assertTrue(s.contains("F"));
        assertTrue(s.contains("G"));
    }

}
