package collection;

import nl.saxion.cds.collection.SaxArrayList;
import nl.saxion.cds.collection.SaxList;
import nl.saxion.cds.collection.exceptions.ElementNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxList {
    private SaxList<String> list;

    @BeforeEach
    void createExampleList() {
        // Example from the Linear Data Structures and Hashing sheets
        list = new SaxList<>();
        list.addElement("2");
        list.addElement("23");
        list.addElement("a");
        list.addElement("dd");
        list.addElement("7a");
    }

    @Test
    void GivenACreatedList_WhenGettingSize_CorrectAmountIsGiven(){
        assertEquals(5, list.getSize());
    }

    @Test
    void GiveACreatedList_WhenGettingTheLastElement_TheCorrectValueIsRetrieved(){
        assertEquals("7a", list.getLastElement());
    }

    @Test
    void GiveAnEmptyList_WhenGettingTheLastElement_ErrorIsThrown(){
        list.clear();
        IndexOutOfBoundsException ex = assertThrows(IndexOutOfBoundsException.class,
                () -> list.getLastElement());
        assertEquals("Index out of bounds", ex.getMessage());
    }

    @Test
    void GivenACreatedList_WhenAddingNewElement_TheElementIsAddedAtTheEndOfTheList(){
        list.addElement("6q");
        assertEquals("6q", list.getLastElement());
    }

    @Test
    void GivenAnEmptyList_WhenAddingNewElement_TheElementIsAddedAsFirstElement(){
        list.clear();
        list.addElement("5");
        assertEquals("5", list.getElementAt(0));
    }

    @Test
    void GivenACreatedList_WhenGettingElementWithIndex_TheCorrectElementIsRetrieved(){
        assertEquals("dd", list.getElementAt(3));
    }

    @Test
    void GivenACreatedList_WhenGettingElementWithIncorrectIndex_ErrorIsThrown(){
        IndexOutOfBoundsException ex = assertThrows(IndexOutOfBoundsException.class,
                () -> list.getElementAt(7));
        assertEquals("Index is out of bounds", ex.getMessage());
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.getElementAt(-1));
    }

    @Test
    void GivenACreatedList_WhenClearingIt_TheListIsEmpty(){
        list.clear();
        assertEquals(0, list.getSize());
    }

    @Test
    void GivenACreatedList_WhenCheckingIfItIsEmpty_FalseIsReturned(){
        assertFalse(list.isEmpty());
    }

    @Test
    void GivenACreatedList_WhenAddingElementAtIndex_TheElementIsAddedAtTheCorrectPlace(){
        list.addElementAt("10", 2);
        assertEquals("10", list.getElementAt(2));
    }

    @Test
    void GivenACreatedList_WhenAddingElementAtIndex0_TheElementIsAddedAtTheFirstPlace(){
        list.addElementAt("3", 0);
        assertEquals("3", list.getElementAt(0));
    }
    @Test
    void GivenEmptyList_WhenAddingElementAtIndex0_TheElementIsAddedCorrectly(){
        SaxList<String> emptyList = new SaxList<>();
        emptyList.addElementAt("test", 0);
        assertEquals("test", emptyList.getElementAt(0));
    }

    @Test
    void GivenACreatedList_WhenAddingAtIncorrectIndex_ErrorIsThrown(){
        IndexOutOfBoundsException ex = assertThrows(IndexOutOfBoundsException.class,
                () -> list.addElementAt("4n", 6));
        assertEquals("Index is out of bounds", ex.getMessage());
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.addElementAt("4n", -1));
    }

    @Test
    void GivenACreatedList_WhenSettingElementAtIndex_TheElementAtThatIndexIsChanged(){
        list.setElementAt("20", 2);
        assertEquals("20", list.getElementAt(2));
    }


    @Test
    void GivenACreatedList_WhenSettingElementAtIncorrectIndex_ErrorIsThrown(){
        IndexOutOfBoundsException ex = assertThrows(IndexOutOfBoundsException.class,
                () -> list.setElementAt("2", 6));
        assertEquals("Index is out of bounds", ex.getMessage());
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.setElementAt("2", -1));
    }

    @Test
    void GivenACreatedList_WhenRemovingAnElementAtIndex_ElementIsNoLongerInTheList(){
        list.removeElementAt(2);
        assertEquals(4, list.getSize());
        assertEquals("dd", list.getElementAt(2));
    }

    @Test
    void GivenAnEmptyList_WhenRemovingAnElementAtIndex_ReturnsNull(){
        list.clear();
        assertNull(list.removeElementAt(2));
    }

    @Test
    void GivenACreatedList_WhenRemovingAnElementAtIndex0_ElementIsNoLongerInTheList(){
        list.removeElementAt(0);
        assertEquals(4, list.getSize());
        assertEquals("23", list.getElementAt(0));
    }

    @Test
    void GivenACreatedList_WhenRemovingAnElementAtLastIndex_ElementIsNoLongerInTheList(){
        list.removeElementAt(4);
        assertEquals(4, list.getSize());
        assertEquals("dd", list.getLastElement());
    }

    @Test
    void GivenACreatedList_WhenRemovingElementWithIndexBiggerThanTheSize_ErrorIsThrown(){
        IndexOutOfBoundsException ex = assertThrows(IndexOutOfBoundsException.class,
                () -> list.removeElementAt(6));
        assertEquals("Index out of bounds", ex.getMessage());
    }

    @Test
    void GivenACreatedList_WhenGettingTheIndexOfAnElement_CorrectNumberIsRetrieved(){
        assertEquals(4, list.getIndexOfElement("7a"));
    }

    @Test
    void GivenACreatedList_WhenGettingTheIndexOfANonExistingElement_ErrorISThrown(){
        ElementNotFoundException ex = assertThrows(ElementNotFoundException.class,
                () -> list.getIndexOfElement("8s"));
        assertEquals("Value \"8s\" is not found.", ex.getMessage());
    }

    @Test
    void GivenACreatedList_WhenIteratingOverIt_ReturnsCorrectValues(){
        Iterator<String> iterator = list.iterator();
        assertEquals("2", iterator.next());
        assertEquals("23", iterator.next());
    }

    @Test
    void GivenACreatedList_WhenIteratingOverIt_ChecksIfThereIsNextElement(){
        Iterator<String> iterator = list.iterator();
        assertTrue(iterator.hasNext());
        iterator.next();
        assertTrue(iterator.hasNext());
        iterator.next();
        assertTrue(iterator.hasNext());
        iterator.next();
        assertTrue(iterator.hasNext());
        iterator.next();
        assertTrue(iterator.hasNext());
        iterator.next();
        assertFalse(iterator.hasNext());
    }

    @Test
    void GivenAnEmptyList_WhenIteratingOverIt_ThrowsError(){
        list.clear();
        Iterator<String> iterator = list.iterator();
        assertFalse(iterator.hasNext());
        assertThrows(IndexOutOfBoundsException.class,
                iterator::next);
    }

    @Test
    void GivenACreatedList_WhenIteratingAndReachingLastElement_ThrowsError(){
        Iterator<String> iterator = list.iterator();
        iterator.next();
        iterator.next();
        iterator.next();
        iterator.next();
        iterator.next();

        assertFalse(iterator.hasNext());
        assertThrows(IndexOutOfBoundsException.class,
                iterator::next);
    }
    @Test
    void GivenACreatedList_WhenCheckingIfItIsSorted_ReturnsFalse(){
        assertFalse(list.isSorted());
    }

    @Test
    void GivenACreatedList_WhenSortingIt_TheListIsSortedCorrectly(){
        Comparator<String> comparator = String::compareTo;
        list.sort(comparator);
        SaxList<String> expected = new SaxList<>();
        expected.addElement("2");
        expected.addElement("23");
        expected.addElement("7a");
        expected.addElement("a");
        expected.addElement("dd");
        System.out.println(list.toString());
        assertTrue(list.isSorted());
        assertEquals(expected.toString(), list.toString());
    }

    @Test
    void GivenAnIntegerList_WhenSortingIt_TheListIsSortedCorrectly(){
        Comparator<Integer> comparator = Integer::compareTo;
        SaxList<Integer> intList = new SaxList<>();
        intList.addElement(10);
        intList.addElement(5);
        intList.addElement(20);
        intList.sort(comparator);
        assertEquals(3, intList.getSize());
        assertEquals(5, intList.getElementAt(0));
        assertEquals(10, intList.getElementAt(1));
    }



}
