package collection;

import nl.saxion.cds.collection.SaxHeap;
import nl.saxion.cds.collection.exceptions.EmptyCollectionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxMinHeap {
    private SaxHeap<Integer> heap;

    @BeforeEach
    void createSampleHeap() {
        heap = new SaxHeap<>(Integer::compareTo);
        heap.push(13);
        heap.push(21);
        heap.push(16);
        heap.push(19);
        heap.push(31);
        heap.push(24);
        heap.push(68);
        heap.push(65);
        heap.push(26);
        heap.push(32);
    }

    @Test
    void GivenSampleHeap_ConfirmCorrectContent() {
        assertEquals(10, heap.getSize());
        assertEquals(13, heap.peek());
        assertEquals("[13, 19, 16, 21, 31, 24, 68, 65, 26, 32]", heap.toString());
//        System.out.println(heap.graphViz());
    }

    @Test
    void GivenSampleHeap_WhenEmptying_ConfirmCorrectSequenceOfValues() {
        assertEquals(13, heap.pop());
        assertEquals(16, heap.pop());
        assertEquals(19, heap.pop());
        assertEquals(21, heap.pop());
        assertEquals(24, heap.pop());
        assertEquals(26, heap.pop());
        assertEquals(31, heap.pop());
        assertEquals(32, heap.pop());
        assertEquals(65, heap.pop());
        assertEquals(68, heap.pop());
        assertEquals(0, heap.getSize());
        assertThrows(EmptyCollectionException.class, heap::peek);
        assertThrows(EmptyCollectionException.class, heap::pop);
    }

    @Test
    void GivenSampleHeap_WhenClearingIt_ItISEmpty(){
        heap.clear();
        assertEquals(0, heap.getSize());
        assertThrows(EmptyCollectionException.class, heap::peek);
        assertThrows(EmptyCollectionException.class, heap::pop);
    }

    @Test
    void GivenSampleHeap_WhenIteratingOverIt_CorrectValueISReturned(){
        Iterator<Integer> it = heap.iterator();
        assertEquals(13, it.next());
        assertEquals(19, it.next());
        assertEquals(16, it.next());
        assertEquals(21, it.next());
    }

    @Test
    void GivenEmptyHeap_WhenIteratingOverIt_HasNextReturnsFalse(){
        heap.clear();
        Iterator<Integer> it = heap.iterator();
        assertFalse(it.hasNext());
    }

    @Test
    void GivenSampleHeap_WhenIteratingIt_HasNextThrowsCorrectValues(){
        Iterator<Integer> it = heap.iterator();
        assertEquals(13, it.next());
        assertTrue(it.hasNext());
        assertEquals(19, it.next());
        assertTrue(it.hasNext());
        assertEquals(16, it.next());
        assertTrue(it.hasNext());
        assertEquals(21, it.next());
        assertTrue(it.hasNext());
        assertEquals(31, it.next());
        assertTrue(it.hasNext());
        assertEquals(24, it.next());
        assertTrue(it.hasNext());
        assertEquals(68, it.next());
        assertTrue(it.hasNext());
        assertEquals(65, it.next());
        assertTrue(it.hasNext());
        assertEquals(26, it.next());
        assertTrue(it.hasNext());
        assertEquals(32, it.next());
        assertFalse(it.hasNext());
        assertThrows(IndexOutOfBoundsException.class, it::next);
    }

    @Test
    void GivenSampleTree_WhenPushingSmallestNumber_ItGetsToTheRoot(){
        int smallestValue = 10;
        heap.push(smallestValue);
        assertEquals(10, heap.peek());
    }

    @Test
    void push_CoversStopsSiftingUpEarly() {
        int elementThatStaysLow = 40;
        heap.push(elementThatStaysLow);

        assertEquals(13, heap.peek());
    }




}
