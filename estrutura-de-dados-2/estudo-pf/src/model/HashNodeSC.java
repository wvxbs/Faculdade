package model;

public class HashNodeSC<Key, Value> {
    private Key key;
    private Value value;
    private HashNodeSC<Key, Value> next;

    public HashNodeSC(Key key, Value value, HashNodeSC<Key, Value> next) {
        this.key = key;
        this.value = value;
        this.next = next;
    }

    public Key getKey() {
        return key;
    }

    public void setKey(Key key) {
        this.key = key;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    public HashNodeSC<Key, Value> getNext() {
        return next;
    }

    public void setNext(HashNodeSC<Key, Value> next) {
        this.next = next;
    }
}
