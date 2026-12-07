package tree;

import java.util.PriorityQueue;
import model.HuffmanNode;

public class HuffmanTree {
    private HuffmanNode root;
    private final String[] tabelaCodigos = new String[256];

    public void construir(String texto) {
        for (int i = 0; i < tabelaCodigos.length; i++) {
            tabelaCodigos[i] = null;
        }

        if (texto == null || texto.isEmpty()) {
            root = null;
            return;
        }

        // Passo 1: Frequência dos caracteres (ASCII 256)
        int[] frequencias = new int[256];
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < 256) {
                frequencias[c]++;
            }
        }

        // Passo 2: Min-Heap com os nós folha
        PriorityQueue<HuffmanNode> minHeap = new PriorityQueue<>();
        for (int c = 0; c < 256; c++) {
            if (frequencias[c] > 0) {
                minHeap.add(new HuffmanNode((char) c, frequencias[c], null, null));
            }
        }

        // Passo 3: Combinar os dois nós de menor frequência até restar a raiz
        while (minHeap.size() > 1) {
            HuffmanNode esq = minHeap.poll();
            HuffmanNode dir = minHeap.poll();
            int freqCombinada = esq.getFrequencia() + dir.getFrequencia();
            HuffmanNode pai = new HuffmanNode('\0', freqCombinada, esq, dir);
            minHeap.add(pai);
        }

        root = minHeap.poll();

        // Passo 4: Gerar tabela de códigos ('0' esquerda, '1' direita)
        if (root != null) {
            if (root.isFolha()) {
                tabelaCodigos[root.getCaractere()] = "0";
            } else {
                gerarCodigosRec(root, "", tabelaCodigos);
            }
        }
    }

    private void gerarCodigosRec(HuffmanNode atual, String caminho, String[] tabela) {
        if (atual == null) {
            return;
        }
        if (atual.isFolha()) {
            tabela[atual.getCaractere()] = caminho;
            return;
        }
        gerarCodigosRec(atual.getEsquerda(), caminho + "0", tabela);
        gerarCodigosRec(atual.getDireita(), caminho + "1", tabela);
    }

    // Passo 5: Codificação
    public String codificar(String texto) {
        if (texto == null || texto.isEmpty() || root == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < 256 && tabelaCodigos[c] != null) {
                sb.append(tabelaCodigos[c]);
            }
        }
        return sb.toString();
    }

    // Decodificação percorrendo a árvore bit a bit
    public String decodificar(String bits) {
        if (bits == null || bits.isEmpty() || root == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (root.isFolha()) {
            for (int i = 0; i < bits.length(); i++) {
                sb.append(root.getCaractere());
            }
            return sb.toString();
        }

        HuffmanNode atual = root;
        for (int i = 0; i < bits.length(); i++) {
            char bit = bits.charAt(i);
            if (bit == '0') {
                atual = atual.getEsquerda();
            } else if (bit == '1') {
                atual = atual.getDireita();
            }

            if (atual != null && atual.isFolha()) {
                sb.append(atual.getCaractere());
                atual = root;
            }
        }
        return sb.toString();
    }

    public HuffmanNode getRoot() {
        return root;
    }

    public void setRoot(HuffmanNode root) {
        this.root = root;
    }

    public String[] getTabelaCodigos() {
        return tabelaCodigos;
    }
}