package tree;

import java.util.ArrayList;
import java.util.List;
import model.AVLNode;

public class BinaryTree<Key extends Comparable<Key>, Value> {

    private AVLNode<Key, Value> root;

    public void put(Key key, Value value) {
        if (key == null) {
            return;
        }
        root = putRec(root, key, value);
    }

    private AVLNode<Key, Value> putRec(AVLNode<Key, Value> atual, Key key, Value value) {
        if (atual == null) {
            return new AVLNode<>(key, value);
        }

        int cmp = key.compareTo(atual.getKey());

        if (cmp < 0) {
            atual.setLeft(putRec(atual.getLeft(), key, value));
        } else if (cmp > 0) {
            atual.setRight(putRec(atual.getRight(), key, value));
        } else {
            atual.setVal(value);
        }

        return atual;
    }

    public Value get(Key key) {
        if (key == null) {
            return null;
        }
        return getRec(root, key);
    }

    private Value getRec(AVLNode<Key, Value> atual, Key key) {
        if (atual == null) {
            return null;
        }

        int cmp = key.compareTo(atual.getKey());

        if (cmp < 0) {
            return getRec(atual.getLeft(), key);
        } else if (cmp > 0) {
            return getRec(atual.getRight(), key);
        } else {
            return atual.getVal();
        }
    }

    public void delete(Key key) {
        if (key == null || root == null) {
            return;
        }
        root = deleteRec(root, key);
    }

    private AVLNode<Key, Value> deleteRec(AVLNode<Key, Value> atual, Key key) {
        if (atual == null) {
            return null;
        }

        int cmp = key.compareTo(atual.getKey());

        if (cmp < 0) {
            atual.setLeft(deleteRec(atual.getLeft(), key));
        } else if (cmp > 0) {
            atual.setRight(deleteRec(atual.getRight(), key));
        } else {
            // Grau 0 ou grau 1 com filho à direita
            if (atual.getLeft() == null) {
                return atual.getRight();
            }

            // Grau 1 com filho à esquerda
            if (atual.getRight() == null) {
                return atual.getLeft();
            }

            // Grau 2: substitui pelo sucessor (menor chave da subárvore direita)
            AVLNode<Key, Value> sucessor = menorNoRec(atual.getRight());
            atual.setKey(sucessor.getKey());
            atual.setVal(sucessor.getVal());
            atual.setRight(deleteRec(atual.getRight(), sucessor.getKey()));
        }

        return atual;
    }

    private AVLNode<Key, Value> menorNoRec(AVLNode<Key, Value> no) {
        if (no.getLeft() == null) {
            return no;
        }
        return menorNoRec(no.getLeft());
    }

    public Iterable<Key> keys() {
        List<Key> chaves = new ArrayList<>();
        inOrderKeys(root, chaves);
        return chaves;
    }

    private void inOrderKeys(AVLNode<Key, Value> atual, List<Key> chaves) {
        if (atual == null) {
            return;
        }
        inOrderKeys(atual.getLeft(), chaves);
        chaves.add(atual.getKey());
        inOrderKeys(atual.getRight(), chaves);
    }
}