package collection;

import nl.saxion.cds.collection.SaxHashMap;
import nl.saxion.cds.collection.SaxList;
import nl.saxion.cds.collection.exceptions.DuplicateKeyException;
import nl.saxion.cds.collection.exceptions.KeyNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxHashMap {
    private SaxHashMap<Integer, String> testMap;

    @BeforeEach
    void createTestHashMap() {
        testMap = new SaxHashMap<>(11);
        testMap.put(44, "forty-four");
        testMap.put(15, "fifteen");
        testMap.put(28, "twenty-eight");
        testMap.put(41, "forty-one");
        testMap.put(19, "nineteen");
        testMap.put(32, "thirty-two");
        testMap.put(54, "fifty-four");
    }

    @Test
    void GivenSampleMap_WhenGettingSize_CorrectSizeIsRetrieved(){
        assertEquals(11, testMap.getSize());
    }

    @Test
    void GivenSampleMap_WhenClearingIt_ItGetsEmpty(){
        testMap.clear();
        assertThrows(KeyNotFoundException.class, () -> {
            testMap.get(44);
        });
        assertThrows(KeyNotFoundException.class, () -> {
            testMap.get(28);
        });
    }

    @Test
    void GivenSampleMap_WhenGettingElementByKey_CorrectElementIsRetrieved(){
        assertEquals("forty-four", testMap.get(44));
        assertEquals("fifteen", testMap.get(15));
        assertEquals("twenty-eight", testMap.get(28));
        assertEquals("thirty-two", testMap.get(32));
        assertThrows(KeyNotFoundException.class, () -> {
            testMap.get(66);
        });
    }

    @Test
    void GivenSampleMap_WhenCheckingIfContainsKey_CorrectBooleanIsReturned(){
        assertTrue(testMap.containsKey(15));
        assertTrue(testMap.containsKey(41));
        assertTrue(testMap.containsKey(54));
        assertFalse(testMap.containsKey(92));
        assertFalse(testMap.containsKey(88));

    }

    @Test
    void GivenSampleMap_WhenPuttingAlreadyExistingKey_ExceptionIsThrown(){
        assertThrows(DuplicateKeyException.class, () -> {
            testMap.put(15, "Something");
        });
        assertThrows(DuplicateKeyException.class, () -> {
            testMap.put(28, "Something2");
        });
    }

    @Test
    void GivenSampleMap_WhenRemovingElement_ItGetsRemoved(){
        assertEquals("forty-one", testMap.remove(41));
        assertFalse(testMap.containsKey(41));

        assertEquals("nineteen", testMap.remove(19));
        assertFalse(testMap.containsKey(19));
    }

    @Test
    void GivenSampleMap_WhenRemovingNonExistingKey_ExceptionIsThrown(){
        assertThrows(KeyNotFoundException.class, () -> {
            testMap.remove(90);
        });
        assertThrows(KeyNotFoundException.class, () -> {
            testMap.remove(11);
        });
    }

    @Test
    void GivenSampleMap_WhenGettingListOfKeys_CorrectListIsRetrieved(){
        assertTrue(testMap.getKeys().contains(44));
        assertTrue(testMap.getKeys().contains(15));
        assertTrue(testMap.getKeys().contains(28));
        assertTrue(testMap.getKeys().contains(41));
        assertTrue(testMap.getKeys().contains(19));
        assertTrue(testMap.getKeys().contains(32));
        assertTrue(testMap.getKeys().contains(54));

    }

    @Test
    void GivenSampleMap_WhenIteratingOverIt_CorrectValueIsRetrieved(){
        Iterator<String> it = testMap.iterator();
        assertTrue(it.hasNext());
        assertEquals("forty-four", it.next());

        assertTrue(it.hasNext());
        assertEquals("fifty-four", it.next());

        assertTrue(it.hasNext());
        assertEquals("fifteen", it.next());

        assertTrue(it.hasNext());
        assertEquals("twenty-eight", it.next());

        assertTrue(it.hasNext());
        assertEquals("forty-one", it.next());

        assertTrue(it.hasNext());
        assertEquals("nineteen", it.next());

        assertTrue(it.hasNext());
        assertEquals("thirty-two", it.next());

        assertFalse(it.hasNext());
        assertThrows(IndexOutOfBoundsException.class, it::next);
    }





}
