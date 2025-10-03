package collection;

import nl.saxion.cds.collection.SaxBinarySearchTree;
import nl.saxion.cds.collection.exceptions.ElementNotFoundException;
import nl.saxion.cds.collection.exceptions.NullNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxTree {
    private SaxBinarySearchTree<Character> testTree;

    @BeforeEach
    void createSampleTree() {
        // Create sheet 17 example 1
        testTree = new SaxBinarySearchTree<>(Character::compareTo);
        testTree.add('D');
        testTree.add('B');
        testTree.add('F');
        testTree.add('A');
        testTree.add('C');
        testTree.add('E');
        testTree.add('G');
    }

    @Test
    public void GivenSampleTree_ConfirmCorrectInOrderSequence() {
        assertEquals("[A, B, C, D, E, F, G]", testTree.toString());
    }

    @Test
    public void GivenSampleTree_ConfirmCorrectSize(){
        assertEquals(7, testTree.getSize());
    }

    @Test
    public void GivenSampleTree_WhenClearingIt_TheTreeIsEmpty(){
        testTree.clear();
        assertEquals(0, testTree.getSize());
        assertEquals("[]", testTree.toString());
    }

    @Test
    public void GivenSampleTree_WhenIteratingIt_TheCorrectElementIsRetrieved(){
        Iterator<Character> iterator = testTree.iterator();
        iterator.next();
        assertEquals('B', iterator.next());

    }

    @Test
    public void GivenSampleTree_WhenIteratingIt_AfterTheLastElementHasNextIsFalse(){
        Iterator<Character> iterator = testTree.iterator();
        iterator.next();
        iterator.next();
        iterator.next();
        iterator.next();
        iterator.next();
        iterator.next();
        iterator.next();
        assertFalse(iterator.hasNext());
    }

    @Test
    public void GivenSampleTree_WhenCheckingWhetherThereIsAnElement_CorrectBooleanIsReturned(){
        assertTrue(testTree.contains('E'));
        assertFalse(testTree.contains('Z'));
    }

    @Test
    public void GivenSampleTree_WhenCheckingHeight_CorrectValueIsReturned(){
        assertEquals(2, testTree.getHeight());
        testTree.add('H');
        testTree.add('I');
        assertEquals(4, testTree.getHeight());
    }

    @Test
    public void GivenSampleTree_WhenCheckingBalance_CorrectStateIsReturned(){
        assertTrue(testTree.isBalanced());
    }

    @Test
    public void GivenSampleTree_WhenAddingCharacters_TreeIsUnbalanced(){
        testTree.add('H');
        testTree.add('I');
        testTree.add('J');
        assertFalse(testTree.isBalanced());
    }
}
