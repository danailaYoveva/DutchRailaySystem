package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.EmptyCollectionException;

import java.util.Comparator;
import java.util.Iterator;

public class SaxHeap<T> implements SaxOrderedCollection<T> {
    private final Comparator<T> comparator;
    private final SaxArrayList<T> arrayList = new SaxArrayList<>();

    public SaxHeap(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    @Override
    public int getSize() {
        return arrayList.getSize();
    }

    @Override
    public void clear() {
        arrayList.clear();
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        // TODO: implement method
        return "";
    }

    @Override
    public String toString() {
        return arrayList.toString();
    }

    @Override
    public void push(T element) {
        if(getSize() == 0){
            arrayList.addElement(element);
        } else {
            arrayList.addElementAt(element, getSize());
            findPlaceOfElement(element);
        }
    }

    private void findPlaceOfElement(T element){
        int posCurrent = arrayList.getIndexOfElement(element);
        if(posCurrent != 0){
            int posParent = (posCurrent - 1) / 2;
            T parentElement = arrayList.getElementAt(posParent);
            if(comparator.compare(parentElement, element) > 0){
                arrayList.setElementAt(element, posParent);
                arrayList.setElementAt(parentElement, posCurrent);
                findPlaceOfElement(element);
            }
        }

    }

    /**
     * Removes the root element from this heap.
     *
     * @return the removed element.
     */
    @Override
    public T pop() throws EmptyCollectionException {
        if(getSize() == 0){
            throw new EmptyCollectionException();
        }
        T removableElement = arrayList.getElementAt(0);
        int indexOfLastElement = arrayList.getSize() - 1;
        T lastElement = arrayList.getElementAt(indexOfLastElement);
        arrayList.setElementAt(lastElement, 0);
        arrayList.removeElementAt(indexOfLastElement);
        if(arrayList.getSize() != 0){
            findPlaceOfLastElement(lastElement);
        }
        return removableElement;
    }

    private void findPlaceOfLastElement(T element){
        int posCurrent = arrayList.getIndexOfElement(element);
        int childLeftPos = 2 * posCurrent + 1;
        int childRightPos = 2 * posCurrent + 2;

        boolean wasSwapped = false;
        int swapPos = -1;

        if (childLeftPos < getSize() && childRightPos < getSize()){
            T leftChild = arrayList.getElementAt(childLeftPos);
            T rightChild = arrayList.getElementAt(childRightPos);

            if(comparator.compare(leftChild, rightChild) < 0) {
                if(comparator.compare(element, leftChild) > 0){
                    swapPos = childLeftPos;
                    wasSwapped = true;
                }
            } else {
                if (comparator.compare(element, rightChild) > 0){
                    swapPos = childRightPos;
                    wasSwapped = true;
                }
            }

        } else if (childLeftPos < getSize()) {
            T leftChild = arrayList.getElementAt(childLeftPos);

            if(comparator.compare(element, leftChild) > 0) {
                swapPos = childLeftPos;
                wasSwapped = true;
            }
        }

        if (wasSwapped) {
            T childToSwap = arrayList.getElementAt(swapPos);

            arrayList.setElementAt(childToSwap, posCurrent);
            arrayList.setElementAt(element, swapPos);

            findPlaceOfLastElement(element);
        }
    }

    @Override
    public T peek() throws EmptyCollectionException {
        if(getSize() == 0){
            throw new EmptyCollectionException();
        }
        return arrayList.getElementAt(0);

    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private int currentIndex = 0;
            @Override
            public boolean hasNext() {
                return currentIndex < getSize();
            }

            @Override
            public T next() {
                if(!hasNext()){
                    throw new IndexOutOfBoundsException();
                }
                T element = arrayList.getElementAt(currentIndex);
                currentIndex++;
                return element;
            }
        };
    }

}
