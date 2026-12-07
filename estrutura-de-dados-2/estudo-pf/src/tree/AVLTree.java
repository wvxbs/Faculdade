package tree;

import java.util.ArrayList;
import java.util.List;
import model.AVLNode;

public class AVLTree<Key extends Comparable<Key>, Value> {

    private AVLNode<Key, Value> root;

    private int getHeight(AVLNode<Key, Value> atual) {
        if (atual == null) return 0;

        return atual.getHeight();
    }

    private void updateHeight(AVLNode<Key, Value> atual) {
        if(atual != null) {
            int altLeft = getHeight(atual.getLeft());
            int altRight = getHeight(atual.getRight());

            int maior = 1 + Math.max(altLeft, altRight);

            atual.setHeight(maior);
        }
    }

    private int getBalance(AVLNode<Key, Value> atual) {
        if(atual == null) 
            return 0;

        return 
            getHeight(atual.getRight()) - getHeight(atual.getLeft());
    }

    private AVLNode<Key, Value> rotateRight(AVLNode<Key, Value> p) {
        AVLNode<Key, Value> q = p.getLeft();
        AVLNode<Key, Value> temp = q.getRight();

        q.setRight(p);
        p.setLeft(temp);

        updateHeight(p);
        updateHeight(q);

        return q;
    }

    private AVLNode<Key, Value> rotateLeft(AVLNode<Key, Value> p) {
        AVLNode<Key, Value> q = p.getRight();
        AVLNode<Key, Value> temp = q.getLeft();

        q.setLeft(p);
        p.setRight(temp);

        updateHeight(p);
        updateHeight(q);

        return q;
    }

    private AVLNode<Key, Value> rotateLeftRight(AVLNode<Key, Value> atual) {
        atual.setLeft(rotateLeft(atual.getLeft()));
        return rotateRight(atual);  
    }

    private AVLNode<Key, Value> rotateRightLeft(AVLNode<Key, Value> atual) {
        atual.setRight(rotateRight(atual.getRight()));
        return rotateLeft(atual);  
    }

    private AVLNode<Key, Value> rebalance(AVLNode<Key, Value> no) {
        if (no == null) {
            return null;
        }

        updateHeight(no);
        int fb = getBalance(no); // altura direita - altura esquerda[span_0](start_span)[span_0](end_span)

        // Desbalanceado para a direita (FB == 2)
        if (fb > 1) {
            if (getBalance(no.getRight()) < 0) {
                // Filho à direita tem FB com sinal oposto -> rotação dupla RL[span_1](start_span)[span_1](end_span)
                return rotateRightLeft(no);
            }
            // Filho à direita tem mesmo sinal -> rotação simples à esquerda[span_2](start_span)[span_2](end_span)
            return rotateLeft(no);
        }

        // Desbalanceado para a esquerda (FB == -2)
        if (fb < -1) {
            if (getBalance(no.getLeft()) > 0) {
                // Filho à esquerda tem FB com sinal oposto -> rotação dupla LR[span_3](start_span)[span_3](end_span)
                return rotateLeftRight(no);
            }
            // Filho à esquerda tem mesmo sinal -> rotação simples à direita[span_4](start_span)[span_4](end_span)
            return rotateRight(no);
        }

        return no;
    }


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

        return rebalance(atual);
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
                return rebalance(atual.getRight());
            }

            // Grau 1 com filho à esquerda
            if (atual.getRight() == null) {
                return rebalance(atual.getLeft());
            }

            // Grau 2: substitui pelo sucessor (menor chave da subárvore direita)
            AVLNode<Key, Value> sucessor = menorNoRec(atual.getRight());
            atual.setKey(sucessor.getKey());
            atual.setVal(sucessor.getVal());
            atual.setRight(deleteRec(atual.getRight(), sucessor.getKey()));
        }

        return rebalance(atual);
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