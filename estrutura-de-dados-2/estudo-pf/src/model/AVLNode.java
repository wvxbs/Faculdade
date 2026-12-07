package model;

public class AVLNode <Key extends Comparable<Key>,Value>{
    private Key key;
    private Value val;
    private int height;
    private AVLNode<Key, Value> left, right;

    public AVLNode(Key key, Value val) {
        this.key = key;
        this.val = val;
        this.height = 1;
    }

    public Key getKey() {
        return key;
    }

    public void setKey(Key key) {
        this.key = key;
    }

    public Value getVal() {
        return val;
    }

    public void setVal(Value val) {
        this.val = val;
    }

    public AVLNode<Key, Value> getLeft() {
        return left;
    }

    public void setLeft(AVLNode<Key, Value> left) {
        this.left = left;
    }

    public AVLNode<Key, Value> getRight() {
        return right;
    }

    public void setRight(AVLNode<Key, Value> right) {
        this.right = right;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}