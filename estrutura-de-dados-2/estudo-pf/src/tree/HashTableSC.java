package tree;

import model.HashNodeSC;

public class HashTableSC<Key, Value> {
    private HashNodeSC<Key, Value>[] table;
    private int m;
    private int size;

    @SuppressWarnings("unchecked")
    public HashTableSC(int m) {
        this.m = Math.max(1, m);
        this.table = (HashNodeSC<Key, Value>[]) new HashNodeSC[this.m];
        this.size = 0;
    }

    private int hash(Key key) {
        return (key.hashCode() & 0x7fffffff) % m;
    }

    public void put(Key key, Value value) {
        if (key == null) {
            return;
        }

        int idx = hash(key);
        HashNodeSC<Key, Value> atual = table[idx];

        while (atual != null) {
            if (atual.getKey().equals(key)) {
                atual.setValue(value);
                return;
            }
            atual = atual.getNext();
        }

        HashNodeSC<Key, Value> novo = new HashNodeSC<>(key, value, table[idx]);
        table[idx] = novo;
        size++;
    }

    public Value get(Key key) {
        if (key == null) {
            return null;
        }

        int idx = hash(key);
        HashNodeSC<Key, Value> atual = table[idx];

        while (atual != null) {
            if (atual.getKey().equals(key)) {
                return atual.getValue();
            }
            atual = atual.getNext();
        }

        return null;
    }

    public Value remove(Key key) {
        if (key == null) {
            return null;
        }

        int idx = hash(key);
        HashNodeSC<Key, Value> atual = table[idx];
        HashNodeSC<Key, Value> anterior = null;

        while (atual != null) {
            if (atual.getKey().equals(key)) {
                Value removido = atual.getValue();
                if (anterior == null) {
                    table[idx] = atual.getNext();
                } else {
                    anterior.setNext(atual.getNext());
                }
                size--;
                return removido;
            }
            anterior = atual;
            atual = atual.getNext();
        }

        return null;
    }

    public HashNodeSC<Key, Value>[] getTable() {
        return table;
    }

    public void setTable(HashNodeSC<Key, Value>[] table) {
        this.table = table;
    }

    public int getM() {
        return m;
    }

    public void setM(int m) {
        this.m = m;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}