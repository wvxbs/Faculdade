package tree;

import model.HashNodeOA;

public class HashTableOA<Key, Value> {
    private HashNodeOA<Key, Value>[] table;
    private int m;
    private int size;

    @SuppressWarnings("unchecked")
    public HashTableOA(int m) {
        this.m = Math.max(1, m);
        this.table = (HashNodeOA<Key, Value>[]) new HashNodeOA[this.m];
        for (int i = 0; i < this.m; i++) {
            this.table[i] = new HashNodeOA<>();
        }
        this.size = 0;
    }

    private int baseHash(Key key) {
        return (key.hashCode() & 0x7fffffff) % m;
    }

    private int probeHash(Key key, int i) {
        return (baseHash(key) + i) % m;
    }

    public void put(Key key, Value value) {
        if (key == null) {
            return;
        }

        int primeiroRemovido = -1;

        for (int i = 0; i < m; i++) {
            int idx = probeHash(key, i);
            HashNodeOA<Key, Value> no = table[idx];

            if (no.getState() == HashNodeOA.State.OCUPADO) {
                if (no.getKey().equals(key)) {
                    no.setValue(value);
                    return;
                }
            } else if (no.getState() == HashNodeOA.State.REMOVIDO) {
                if (primeiroRemovido == -1) {
                    primeiroRemovido = idx;
                }
            } else { // VAZIO
                int destino = (primeiroRemovido != -1) ? primeiroRemovido : idx;
                table[destino].setKey(key);
                table[destino].setValue(value);
                table[destino].setState(HashNodeOA.State.OCUPADO);
                size++;
                return;
            }
        }

        if (primeiroRemovido != -1) {
            table[primeiroRemovido].setKey(key);
            table[primeiroRemovido].setValue(value);
            table[primeiroRemovido].setState(HashNodeOA.State.OCUPADO);
            size++;
        }
    }

    public Value get(Key key) {
        if (key == null) {
            return null;
        }

        for (int i = 0; i < m; i++) {
            int idx = probeHash(key, i);
            HashNodeOA<Key, Value> no = table[idx];

            if (no.getState() == HashNodeOA.State.VAZIO) {
                return null;
            }
            if (no.getState() == HashNodeOA.State.OCUPADO && no.getKey().equals(key)) {
                return no.getValue();
            }
        }

        return null;
    }

    public Value remove(Key key) {
        if (key == null) {
            return null;
        }

        for (int i = 0; i < m; i++) {
            int idx = probeHash(key, i);
            HashNodeOA<Key, Value> no = table[idx];

            if (no.getState() == HashNodeOA.State.VAZIO) {
                return null;
            }
            if (no.getState() == HashNodeOA.State.OCUPADO && no.getKey().equals(key)) {
                Value antigo = no.getValue();
                no.setKey(null);
                no.setValue(null);
                no.setState(HashNodeOA.State.REMOVIDO);
                size--;
                return antigo;
            }
        }

        return null;
    }

    public HashNodeOA<Key, Value>[] getTable() {
        return table;
    }

    public void setTable(HashNodeOA<Key, Value>[] table) {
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