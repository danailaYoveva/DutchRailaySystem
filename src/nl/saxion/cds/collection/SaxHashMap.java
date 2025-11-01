package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.DuplicateKeyException;
import nl.saxion.cds.collection.exceptions.KeyNotFoundException;

import java.util.Arrays;
import java.util.Iterator;

public class SaxHashMap<K, T> implements SaxCollection<T> {
    private final Tuple<K, T>[] list;

    public SaxHashMap() {
        // TODO: implement method
        list = new Tuple[15];
    }

    public SaxHashMap(int capacity) {
        // TODO: implement method
        list = new Tuple[capacity];
    }

    @Override
    public int getSize() {
        // TODO: implement method
        return list.length;
    }

    @Override
    public void clear() {
        // TODO: implement method
        Arrays.fill(list, null);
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
     * Does the given key equals a given key in the key's collection?
     *
     * @param key key to search for
     * @return if the key exists
     */
    public boolean containsKey(K key) {
        // TODO: implement method
        for(Tuple<K, T> t: list){
            if(t != null){
                if(t.getKey().equals(key)){
                    return true;
                }
            }

        }
        return false;
    }

    /**
     * Get an element which is mapped to the key.
     *
     * @param key key which is mapped to element to be found
     * @return the element mapped to the key
     * @throws KeyNotFoundException if the key is not part of the collection
     */

    public T get(K key) {
        // TODO: implement method
        for (Tuple<K, T> t : list) {
            if(t != null){
                if (t.getKey().equals(key)) {
                    return t.getValue();
                }
            }

        }
        throw new KeyNotFoundException(key.toString());

    }

    /**
     * Add the element which will be mapped to the key.
     * A duplicate key will throw a DuplicateKeyException.
     *
     * @param key     key which is mapped to element
     * @param element the element to add
     * @throws DuplicateKeyException if the key is already part of the collection
     */
    public void put(K key, T element) throws DuplicateKeyException {
        // TODO: implement method
        if(containsKey(key)){
            throw new DuplicateKeyException(key.toString());
        }
        int initialHash = Math.abs(key.hashCode());
        int i = 0;
        while(i < list.length){
            int index = (initialHash + i) % list.length;

            if(list[index] == null){
                list[index] = new Tuple<>(key, element);
                break;
            }

            i++;
        }
    }

    /**
     * Remove the element which is mapped with the key from the collection
     *
     * @param key key which is mapped to element
     * @return the element which is removed from the collection
     * @throws KeyNotFoundException if the key is not part oif the collection
     */
    public T remove(K key) throws KeyNotFoundException {
        // TODO: implement method
        if(!containsKey(key)){
            throw new KeyNotFoundException(key.toString());
        }
        T result = null;
        for(int i = 0; i < list.length; i++){
            if(list[i] != null){
                if(list[i].getKey().equals(key)){
                    result = list[i].getValue();
                    list[i] = null;
                }
            }

        }
        return result;
    }

    /**
     * Returns the keys.
     *
     * @return a copy of an indexable collection of keys.
     */
    public SaxList<K> getKeys() {
        // TODO: implement method
        SaxList<K> keys = new SaxList<>();
        for(Tuple<K, T> t: list){
            if(t != null){
                keys.addElement(t.getKey());
            }
        }
        return keys;
    }

    /**
     * Updates the value of an already existing key.
     * @throws KeyNotFoundException if the key does not exist.
     */
    public void updateValue(K key, T newValue) throws KeyNotFoundException {
        int initialHash = Math.abs(key.hashCode());
        int i = 0;

        while (i < list.length) {
            int index = (initialHash + i) % list.length;

            if (list[index] == null) {
                throw new KeyNotFoundException(key.toString());
            }

            if (list[index].getKey().equals(key)) {
                list[index].setValue(newValue);
                return;
            }
            i++;
        }

        throw new KeyNotFoundException(key.toString());
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            int index = 0;
            @Override
            public boolean hasNext() {
                // TODO: implement method
                while (index < list.length && list[index] == null) {
                    index++;
                }
                return index < list.length;
            }

            @Override
            public T next() {
                // TODO: implement method
                while (index < list.length && list[index] == null) {
                    index++;
                }
                if(!hasNext()){
                    throw new IndexOutOfBoundsException();
                }
                T value = list[index].getValue();
                index++;
                return value;
            }
        };
    }
}
