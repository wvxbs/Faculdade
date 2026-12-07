package model;

public class AVLTreeNode<T> {
    private AVLTreeNode<T> left;
    private AVLTreeNode<T> right;
    private T value;

    public AVLTreeNode(AVLTreeNode<T> left, AVLTreeNode<T> right, T value) {
        this.left = left;
        this.right = right;
        this.value = value;
    }

    public AVLTreeNode<T> getLeft() {
        return left;
    }

    public void setLeft(AVLTreeNode<T> left) {
        this.left = left;
    }

    public AVLTreeNode<T> getRight() {
        return right;
    }

    public void setRight(AVLTreeNode<T> right) {
        this.right = right;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}