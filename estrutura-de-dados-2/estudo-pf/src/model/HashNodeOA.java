package model;

public class HashNodeOA<Key, Value> {
    public enum State {
        VAZIO,
        OCUPADO,
        REMOVIDO
    }

    private Key key;
    private Value value;
    private State state;

    public HashNodeOA() {
        this.state = State.VAZIO;
    }

    public HashNodeOA(Key key, Value value, State state) {
        this.key = key;
        this.value = value;
        this.state = state;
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

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }
}