package model;

public class BTNode <Key extends Comparable<Key>,Value>{
    private Key key;
    private Value val;
    private BTNode<Key, Value> left, right;

    public BTNode(Key key, Value val){
        this.key = key;
        this.val = val;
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

    public BTNode<Key, Value> getLeft() {
        return left;
    }

    public void setLeft(BTNode<Key, Value> left) {
        this.left = left;
    }

    public BTNode<Key, Value> getRight() {
        return right;
    }

    public void setRight(BTNode<Key, Value> right) {
        this.right = right;
    }
}