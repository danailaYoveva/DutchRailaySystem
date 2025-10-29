package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.ElementNotFoundException;
import nl.saxion.cds.collection.exceptions.NullNotAllowedException;

import java.util.Comparator;
import java.util.Iterator;

/**
 * A binary search tree, in which each element is stored in a node, which can reference to a left
 * child node and a right child node and where the element of the left child (if any) is smaller or
 * equal than that the element of the parent node while the element of the right child (if any) node
 * is always bigger.
 *
 * @param <T> the type of elements to store
 */
public class SaxBinarySearchTree<T> implements SaxCollection<T> {
    private final Comparator<T> comparator;
    private TreeNode<T> root = null;
    private int size = 0;
    /**
     * Create a SaxBinarySearchTree
     *
     * @param comparator the Comparator to compare different T's
     */
    public SaxBinarySearchTree(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    // *** SaxCollection methods ***

    @Override
    public int getSize() {

        if(root == null){
            return 0;
        }
        return size;
    }

    @Override
    public void clear() {

        root = null;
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

    //TODO mention in documentation that you took it from stack overflow :
    // https://stackoverflow.com/questions/4581576/implementing-an-iterator-over-a-binary-search-tree
    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            SaxStack<TreeNode<T>> stack = new SaxStack<>();
            TreeNode<T> currentNode = root;
            @Override
            public boolean hasNext() {

                return (stack.getSize() != 0 || currentNode != null);
            }

            @Override
            public T next() {

                if (!hasNext()) {
                    throw new IndexOutOfBoundsException();
                }
                while(currentNode != null){
                    stack.push(currentNode);
                    currentNode = currentNode.getLeft();
                }
                currentNode = stack.pop();
                TreeNode<T> node = currentNode;
                currentNode = currentNode.getRight();
                return node.getValue();


            }
        };
    }

    public Iterator<TreeNode<T>> nodeIterator() {
        return new Iterator<>() {
            SaxStack<TreeNode<T>> stack = new SaxStack<>();
            TreeNode<T> currentNode = root;

            @Override
            public boolean hasNext() {

                return (stack.getSize() != 0 || stack.getSize() > 0);
            }

            @Override
            public TreeNode<T> next() {

                while (currentNode != null) {
                    stack.push(currentNode);
                    currentNode = currentNode.getLeft();
                }
                currentNode = stack.pop();
                TreeNode<T> node = currentNode;
                currentNode = currentNode.getRight();
                return node;


            }
        };
    }

    public void add(T element) throws NullNotAllowedException {
        if(element ==  null){
            throw new NullNotAllowedException();
        }

        if (root == null) {
            root = new TreeNode<>(element);
        } else {
            TreeNode<T> current = root;
            while(true){
                if(comparator.compare(current.getValue(), element) > 0){
                    if(current.getLeft() == null){
                        current.setLeft(new TreeNode<>(element));
                        break;
                    }
                    current = current.getLeft();
                } else {
                    if(current.getRight() == null){
                        current.setRight(new TreeNode<>(element));
                        break;
                    }
                    current = current.getRight();
                }
            }
        }

        size++;
    }

    /**
     * Removes the provided element from this binary search tree.
     *
     * @param element the element to remove.
     * @throws ElementNotFoundException if the element is not found.
     */
    public void remove(T element) throws ElementNotFoundException, NullNotAllowedException {
        // TODO: implement method
        if(element == null){
            throw new NullNotAllowedException();
        }
//        TreeNode<T> node = root;
//        while(node != null && !node.getValue().equals(element)){
//            if(comparator.compare(element, node.getValue()) < 0){
//                node = node.getLeft();
//            } else if (comparator.compare(element, node.getValue()) > 0) {
//                node = node.getRight();
//            }
//        }
//        if(node == null){
//            throw new ElementNotFoundException(element.toString());
//        }
        root = removeNode(root, element);
    }

    private TreeNode<T> removeNode(TreeNode<T> current, T element){
//        //leaf
//        if(node.isLeaf()){
//            return null;
//        }
//        //one child
//        if(node.getLeft() == null){
//            return node.getRight();
//        } else if (node.getRight() == null) {
//            return node.getLeft();
//        } else {
//            //2 children
//            TreeNode<T> smallest = node.getRight();
//            while(smallest.getLeft() != null){
//                smallest = smallest.getLeft();
//            }
//            node.setValue(smallest.getValue());
//            node.setRight(removeNode(node.getRight()));
//        }
//        size--;
//        return node;

        if (current == null) {
            throw new ElementNotFoundException("Element is not found.");
        }
        if (comparator.compare(element, current.getValue()) < 0) {
            current.setLeft(removeNode(current.getLeft(), element));
            return current;
        } else if (comparator.compare(element, current.getValue()) > 0) {
            current.setRight(removeNode(current.getRight(), element));
            return current;
        } else {
            size--;

            if (current.getLeft() == null) {
                return current.getRight();
            }
            if (current.getRight() == null) {
                return current.getLeft();
            }
            TreeNode<T> smallest = current.getRight();
            while (smallest.getLeft() != null) {
                smallest = smallest.getLeft();
            }
            current.setValue(smallest.getValue());
            current.setRight(removeNode(current.getRight(), smallest.getValue()));

            return current;
        }

    }

    /**
     * Use comparator to find an element.
     *
     * @param element element to search for
     * @return if the element is found (node with an element which compare as 0)
     */
    public boolean contains(T element) {
        // TODO: implement method
        TreeNode<T> current = root;
        while(current != null && !current.getValue().equals(element)){
            if(comparator.compare(current.getValue(), element) < 0){
                current = current.getRight();
            } else {
                current = current.getLeft();
            }
        }
        return current != null;
    }

    /**
     * Determine the longest path (number of edges) from the root to a leaf.
     *
     * @return counted edges
     */
    public int getHeight(){
        return getHeight(root);
    }
    private int getHeight(TreeNode<T> node) {
        // TODO: implement method
        if(node == null){
            return -1;
        }
        int left = getHeight(node.getLeft());
        int right = getHeight(node.getRight());
        return Math.max(left, right) + 1;
    }

    /**
     * Determine if every node in the tree is balanced i.e. difference in height of
     * the child nodes of every node is no more than 1.
     *
     * @return if the BST is balanced or not.
     */
    public boolean isBalanced() {
        // TODO: implement method
        Iterator<TreeNode<T>> iterator = nodeIterator();
        TreeNode<T> node = iterator.next();
           while(true){
               int balance = getHeight(node.getLeft()) - getHeight(node.getRight());
               if(balance > 1 || balance < -1){
                   return false;
               }
               if(!iterator.hasNext()){
                   break;
               }
               node = iterator.next();
           }
        return true;
    }
}
