package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.ElementNotFoundException;

import java.util.Comparator;
import java.util.Iterator;

public class SaxArrayList<T> implements SaxIndexedCollection<T> {
    // Minimal size of the internal array for default constructor
    private static final int MINIMUM_SIZE = 16;
    // Extending means doubling in size, until the size is bigger than this maximum extension size
    private static final int MAXIMUM_EXTENSION = 256;
    private Comparator<T> lastComparator = null; // Comparator used by last sorting

    // Java prohibits creating an array with a generic type, so we use Object
    private Object[] elements;
    // Number of elements in use
    private int size = 0;

    public SaxArrayList() {
        this(MINIMUM_SIZE);
    }

    public SaxArrayList(int capacity) {
        elements = new Object[capacity];
    }

    // SaxCollection methods

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null; // to clear the reference to the element, so it can be garbage collected if no more references exist
        }
        size = 0;
    }

    @Override
    // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
    @SuppressWarnings("unchecked")
    // Ignore this for coverage
    @IgnoreCoverage
    public String graphViz(String name) {
        var builder = new StringBuilder();
        builder.append("digraph ");
        builder.append(name);
        builder.append(" {\n");
        for (int i = 0; i < size - 1; ++i) {
            T from = (T) elements[i];
            T to = (T) elements[i + 1];
            builder.append(String.format("\"%s\" -> \"%s\"\n", (from == null ? "NULL_" + i : from.toString()), (to == null ? "NULL_" + (i + 1) : to.toString())));
        }
        builder.append("}");
        return builder.toString();
    }

    @Override
    public String toString() {
        return defaultToString();
    }

    // SaxIndexedCollection methods

    @Override
    public void addElement(T element) throws IndexOutOfBoundsException {
        int index = checkAndExtendSize(size);
        elements[index] = element;
        resetSorted();
    }

    @Override
    public void addElementAt(T element, int index) throws IndexOutOfBoundsException {
        elements[checkAndExtendSize(index)] = element;
        resetSorted();
    }

    @Override
    public void setElementAt(T element, int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(Integer.toString(index));
        elements[index] = element;
        resetSorted();
    }

    // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
    @SuppressWarnings("unchecked")
    @Override
    public T getElementAt(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(Integer.toString(index));
        return (T) elements[index];
    }

    // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
    @SuppressWarnings("unchecked")
    @Override
    public T getLastElement() throws IndexOutOfBoundsException {
        if (size == 0)
            throw new IndexOutOfBoundsException("empty collection");
        return (T) elements[size - 1];
    }

    @Override
    // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
    @SuppressWarnings("unchecked")
    public T removeElementAt(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(Integer.toString(index));
        T value = (T) elements[index];
        if (index < --size) {

            System.arraycopy(elements, index + 1, elements, index, size - index);
        }
        elements[size] = null;
        resetSorted();
        return value;
    }

    @Override
    public boolean isSorted() {
        return lastComparator!=null;
    }

    /**
     * Recursively do a quick sort (in place) on the elements in ascending order.
     */
    @Override
    public void sort(Comparator<T> comparator) {
        if(size == 1){
            return;
        }
        lastComparator = comparator;
        // TODO: implement quicksort
        quicksort(comparator, 0, size - 1);
    }

    public void quicksort(Comparator<T> comparator, int left, int right){
        if (left < right) {
            int partitionIndex = partition(comparator, left, right);
            quicksort(comparator, left, partitionIndex - 1);
            quicksort(comparator, partitionIndex + 1, right);
        }
    }

    private int partition(Comparator<T> comparator, int left, int right) {
        T pivot = getElementAt(left);
        int l = left;
        int r = right;

        while (l < r) {
            while (l < r && comparator.compare(getElementAt(r), pivot) >= 0) {
                r--;
            }
            while (l < r && comparator.compare(getElementAt(l), pivot) <= 0) {
                l++;
            }
            if (l < r) {
                swap(l, r);
            }
        }

        swap(left, r);

        return r;
    }

    private void swap(int val1, int val2) {
        T temp = (T) elements[val1];
        elements[val1] = elements[val2];
        elements[val2] = temp;
    }

    /**
     * Search a collection lineair, or binary if it is sorted, to find an equal element.
     *
     * @param element element to search for
     * @return index in the collection
     * @throws ElementNotFoundException if not found
     */
    @Override
    public int getIndexOfElement(T element) throws ElementNotFoundException {

        System.out.println("--- Starting search for element: " + element + " ---");

        if (isSorted()) {
            System.out.println("Using Binary Search (List is sorted). Size: " + getSize());
            int left = 0;
            int right = getSize() - 1;

            while(left <= right) {
                int middle = left + (right - left) / 2;
                T middleElement = getElementAt(middle);

                // Log the current search window
                System.out.println("  [Binary Search] Left: " + left + ", Right: " + right + ", Middle: " + middle + ", Middle Element: " + middleElement);

                int comparison = lastComparator.compare(middleElement, element);

                if(comparison == 0){
                    System.out.println("  [Binary Search] SUCCESS! Element found at index: " + middle);
                    return middle;
                } else if(comparison < 0){
                    System.out.println("  [Binary Search] Middle element is LESS than target. Moving left = " + (middle + 1));
                    left = middle + 1;
                } else { // comparison > 0
                    System.out.println("  [Binary Search] Middle element is GREATER than target. Moving right = " + (middle - 1));
                    right = middle - 1;
                }
            }
            System.out.println("  [Binary Search] Loop finished. Element was NOT found in the sorted list.");

        } else {
            System.out.println("Using Linear Search (List is unsorted). Size: " + getSize());
            for(int i = 0; i < getSize(); i++){
                T listElement = getElementAt(i);

                // Log the current element being checked (less verbose than binary search)
                if (i % 10 == 0 || i == getSize() - 1) { // Log every 10th element or the last one
                    System.out.println("  [Linear Search] Checking index: " + i + ", Element: " + listElement);
                }

                if (element == listElement) {
                    System.out.println("  [Linear Search] SUCCESS! Element found at index: " + i + " (Reference Equality).");
                    return i;
                }
                if (element != null && element.equals(listElement)) {
                    System.out.println("  [Linear Search] SUCCESS! Element found at index: " + i + " (Value Equality).");
                    return i;
                }
            }
            System.out.println("  [Linear Search] Loop finished. Element was NOT found in the unsorted list.");
        }

        System.out.println("!!! Failure !!! Element: " + element + " was not found in the list.");
        throw new ElementNotFoundException("Element not found: " + element);
    }

    /**
     * Check if the array of elements can hold another element and if not extend the array.
     * Make room on position index and adjust size.
     *
     * @param index position where to make room for a new element, valid from 0 up to size (size == add at end)
     * @return index
     * @throws IndexOutOfBoundsException index < 0 or > size
     */
    private int checkAndExtendSize(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException(Integer.toString(index));
        if (elements.length < size + 1) {
            // extend array by doubling in size if size is smaller than the maximum extension
            int capacity = elements.length < MAXIMUM_EXTENSION ? elements.length << 1 : elements.length + MAXIMUM_EXTENSION;
            var newElements = new Object[capacity];
            // copy existing elements
            System.arraycopy(elements, 0, newElements, 0, size);
            elements = newElements;
        }
        if (index < size) {
            // Make room for the new element
            System.arraycopy(elements, index, elements, index + 1, size - index);
        }
        ++size;
        return index;
    }

    /**
     * Mark list as not sorted.
     */
    private void resetSorted() {
        lastComparator = null;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {

            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < size;
            }

            @Override
            // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
            @SuppressWarnings("unchecked")
            public T next() {
                return (T) elements[currentIndex++];
            }

            // Remove is not necessary; just for demonstration purposes / as a challenge
            @Override
            public void remove() {
                SaxArrayList.this.removeElementAt(currentIndex - 1);
            }
        };
    }
}
