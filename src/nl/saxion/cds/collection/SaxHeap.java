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
        arrayList.addElement(element);
        int pos = getSize() - 1;
        siftUp(pos);
    }

    private void siftUp(int posCurrent) {
        if (posCurrent <= 0) return;
        T element = arrayList.getElementAt(posCurrent);
        while (posCurrent > 0) {
            int posParent = (posCurrent - 1) / 2;
            T parentElement = arrayList.getElementAt(posParent);
            if (comparator.compare(parentElement, element) > 0) {
                // swap
                arrayList.setElementAt(parentElement, posCurrent);
                arrayList.setElementAt(element, posParent);
                posCurrent = posParent;
            } else {
                break;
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
        if (indexOfLastElement == 0) {
            // only one element
            arrayList.removeElementAt(0);
            return removableElement;
        }
        T lastElement = arrayList.getElementAt(indexOfLastElement);
        // move last element to root
        arrayList.setElementAt(lastElement, 0);
        arrayList.removeElementAt(indexOfLastElement);
        // sift down from root
        siftDown(0);
        return removableElement;
    }

    private void siftDown(int posCurrent) {
        int size = getSize();
        T element = arrayList.getElementAt(posCurrent);
        while (true) {
            int childLeftPos = 2 * posCurrent + 1;
            int childRightPos = 2 * posCurrent + 2;
            if (childLeftPos >= size) break; // no children

            // find smaller child
            int swapPos = childLeftPos;
            if (childRightPos < size) {
                T leftChild = arrayList.getElementAt(childLeftPos);
                T rightChild = arrayList.getElementAt(childRightPos);
                if (comparator.compare(rightChild, leftChild) < 0) {
                    swapPos = childRightPos;
                }
            }

            T child = arrayList.getElementAt(swapPos);
            if (comparator.compare(element, child) > 0) {
                // swap
                arrayList.setElementAt(child, posCurrent);
                arrayList.setElementAt(element, swapPos);
                posCurrent = swapPos;
            } else {
                break;
            }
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
