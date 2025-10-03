package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.ElementNotFoundException;

import java.util.Comparator;
import java.util.Iterator;

public class SaxList<T> implements SaxIndexedCollection<T> {
    private Node<T> first;
    private Node<T> last;
    private int size;


    @Override
    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    @Override
    public void clear() {
        first = null;
        last = null;
        size = 0;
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

    /**
     * Add an element to the end of a list
     *
     * @param element the element to add to this collection.
     */
    @Override
    public void addElement(T element) {
        Node<T> newNode = new Node<>(element);
        if (isEmpty()) {
            first = newNode;
        } else {
            last.setNext(newNode);
            newNode.setPrev(last);
        }
        last = newNode;
        size++;
        assert contains(element): "Element already in the list.";
    }

    /**
     * Add (insert) an element at the given index
     *
     * @param element the element to add to this collection.
     * @param index   where the element is inserted.
     * @throws IndexOutOfBoundsException when the index references an invalid position
     */
    @Override
    public void addElementAt(T element, int index) throws IndexOutOfBoundsException {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        if (index == 0) {
            Node<T> newNode = new Node<>(element);
            if (isEmpty()) {
                first = last = newNode;
            } else {
                newNode.setNext(first);
                first.setPrev(newNode);
                first = newNode;
            }
        } else {
            Node<T> current = first;
            for (int i = 1; i < index; i++) {
                current = current.getNext();
            }
            Node<T> newNode = new Node<>(element);
            Node<T> nextNode = current.getNext();

            newNode.setPrev(current);
            newNode.setNext(nextNode);
            current.setNext(newNode);
            if (nextNode != null) {
                nextNode.setPrev(newNode);
            }

        }
        size++;
    }

    @Override
    public void setElementAt(T element, int index) throws IndexOutOfBoundsException {
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        Node<T> current = first;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        current.setValue(element);

    }

    @Override
    public T getElementAt(int index) throws IndexOutOfBoundsException {
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        Node<T> current = first;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getValue();
    }

    @Override
    public T getLastElement() throws IndexOutOfBoundsException {
        if(last == null){
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return last.getValue();
    }

    @Override
    public T removeElementAt(int index) throws IndexOutOfBoundsException {
        if (isEmpty()) {
            return null;
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        T value;

        if (index == 0) {
            value = first.getValue();
            first = first.getNext();
            if (first != null) {
                first.setPrev(null);
            }
        }

        else if (index == size - 1) {
            value = last.getValue();
            last = last.getPrev();
            if (last != null) {
                last.setNext(null);
            }
        }

        else {
            Node<T> current = first;
            for (int i = 0; i < index; i++) {
                current = current.getNext();
            }
            value = current.getValue();

            Node<T> prev = current.getPrev();
            Node<T> next = current.getNext();

            prev.setNext(next);
            next.setPrev(prev);
        }

        size--;
        return value;
    }

    @Override
    public boolean isSorted() {
        // TODO: implement method
        Node<T> previousElement = first;
        while(previousElement != null && previousElement.getNext() != null){
            if(((Comparable<T>)previousElement.getValue()).compareTo(previousElement.getNext().getValue()) <= 0){
                previousElement = previousElement.getNext();
            } else {
                return false;
            }
        }
        return true;
    }

    /**
     * Sort the collection in place in ascending order,
     * using a simple O(N2) sorting algorithm: selection sort
     *
     * @param comparator sorting comparator
     */
    @Override
    public void sort(Comparator<T> comparator) {
        Node<T> current = first.getNext();
        while (current != null){
            Node<T> next = current.getNext();
            Node<T> prev = current.getPrev();
            while(prev != null &&  comparator.compare(prev.getValue(), current.getValue()) > 0){
                prev = prev.getPrev();
            }
            if (current.getPrev() != prev){

                if(current.getPrev() != null){
                    current.getPrev().setNext(current.getNext());
                }
                if(next != null){
                    next.setPrev(current.getPrev());
                }

                if(prev == null){
                    current.setNext(first);
                    first.setPrev(current);
                    first = current;
                    current.setPrev(null);
                } else {
                    current.setNext(prev.getNext());
                    if (prev.getNext() != null) {
                        prev.getNext().setPrev(current);
                    }
                    prev.setNext(current);
                    current.setPrev(prev);
                }
            }

            current = next;


        }
    }

    @Override
    public int getIndexOfElement(T element) throws ElementNotFoundException {
        Node<T> node = first;
        for(int i = 0; i < size; i++){
            if(node.getValue().equals(element)){
                return i;
            } else {
                node = node.getNext();
            }
        }
        throw new ElementNotFoundException((String) element);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            Node<T> currentNode = first;

            @Override
            public boolean hasNext() {
                return currentNode != null;
            }

            @Override
            public T next() {
                if(!hasNext()){
                    throw new IndexOutOfBoundsException();
                }
                T value = currentNode.getValue();
                currentNode = currentNode.getNext();
                return value;
            }
        };
    }
}
