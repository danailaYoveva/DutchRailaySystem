package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.EmptyCollectionException;

import java.util.Iterator;

public class SaxStack<T> implements SaxOrderedCollection<T> {
    private final SaxList<T> list = new SaxList<>();

    @Override
    public void push(T value) {
        list.addElementAt(value, 0);
    }

    @Override
    public T pop() throws EmptyCollectionException {
        if(list.isEmpty()){
            throw new EmptyCollectionException();
        }
        T element = list.getElementAt(0);
        list.removeElementAt(0);
        return element;

    }

    @Override
    public T peek() throws EmptyCollectionException {
        if(list.isEmpty()){
            throw new EmptyCollectionException();
        }
        return list.getElementAt(0);
    }

    @Override
    public int getSize() {
        return list.getSize();
    }

    @Override
    public void clear() {
        list.clear();
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        // TODO: implement method
        return "";
    }

    @Override
    public String toString() {
        return defaultToString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                return list.iterator().hasNext();
            }

            @Override
            public T next() {
                return list.iterator().next();
            }
        };
    }
}
