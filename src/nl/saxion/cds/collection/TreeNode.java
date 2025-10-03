package nl.saxion.cds.collection;

public class TreeNode<T> {
    private TreeNode<T> parent;
    private TreeNode<T> left;
    private TreeNode<T> right;
    private T value;

    public TreeNode(T value){
        this.value = value;
    }

    public TreeNode<T> getLeft() {
        return left;
    }

    public TreeNode<T> getRight() {
        return right;
    }

    public void setLeft(TreeNode<T> left) {
        this.left = left;
    }

    public void setRight(TreeNode<T> right) {
        this.right = right;
    }

    public T getValue() {
        return value;
    }

    public TreeNode<T> getParent() {
        return parent;
    }

    public void setParent(TreeNode<T> parent) {
        this.parent = parent;
    }

    public boolean isLeaf(){
        return left == null && right == null;
    }

    public void setValue(T value) {
        this.value = value;
    }
}
