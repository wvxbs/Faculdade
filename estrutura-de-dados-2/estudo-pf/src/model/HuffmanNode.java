package model;

public class HuffmanNode implements Comparable<HuffmanNode> {
    private final char caractere;
    private final int frequencia;
    private final HuffmanNode esquerda;
    private final HuffmanNode direita;

    public HuffmanNode(char caractere, int frequencia, HuffmanNode esquerda, HuffmanNode direita) {
        this.caractere = caractere;
        this.frequencia = frequencia;
        this.esquerda = esquerda;
        this.direita = direita;
    }

    public char getCaractere() {
        return caractere;
    }

    public int getFrequencia() {
        return frequencia;
    }

    public HuffmanNode getEsquerda() {
        return esquerda;
    }

    public HuffmanNode getDireita() {
        return direita;
    }

    public boolean isFolha() {
        return esquerda == null && direita == null;
    }

    @Override
    public int compareTo(HuffmanNode outroNo) {
        return Integer.compare(this.frequencia, outroNo.frequencia);
    }
}