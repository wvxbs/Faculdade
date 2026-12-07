import java.util.List;
import java.util.Scanner;
import model.Aluno;
import tree.AVLTree;
import tree.BinaryTree;
import tree.HashTableOA;
import tree.HashTableSC;
import tree.HuffmanTree;

void main() {
  BinaryTree<Integer, String> bst = new BinaryTree<>();
  AVLTree<Integer, String> avl = new AVLTree<>();
  HuffmanTree huffman = new HuffmanTree();
  HashTableSC<Integer, String> hashSc = new HashTableSC<>(7);
  HashTableOA<Integer, String> hashOa = new HashTableOA<>(7);

  List<Aluno> alunosPadrao = List.of(
      new Aluno(10442043, "gabriel ferreira"),
      new Aluno(10442042, "gian lucca campanha ribeiro"),
      new Aluno(10442069, "pedro henrique")
  );

  for (Aluno aluno : alunosPadrao) {
    bst.put(aluno.getRA(), aluno.getNome());
    avl.put(aluno.getRA(), aluno.getNome());
    hashSc.put(aluno.getRA(), aluno.getNome());
    hashOa.put(aluno.getRA(), aluno.getNome());
  }

  Scanner scanner = new Scanner(System.in);
  int opcao;

  do {
    IO.println("\n=== MENU DE ESTRUTURAS ===");
    IO.println("1 - BST");
    IO.println("2 - AVL");
    IO.println("3 - Huffman");
    IO.println("4 - Hash (Encadeamento Separado)");
    IO.println("5 - Hash (Enderecamento Aberto)");
    IO.println("0 - Sair");
    IO.print("Escolha: ");
    opcao = Integer.parseInt(scanner.nextLine().trim());

    switch (opcao) {
      case 1 -> testarBst(bst, alunosPadrao);
      case 2 -> testarAvl(avl);
      case 3 -> testarHuffman(huffman, alunosPadrao);
      case 4 -> testarHashSc(hashSc);
      case 5 -> testarHashOa(hashOa);
      case 0 -> IO.println("Saindo...");
      default -> IO.println("Opcao invalida.");
    }
  } while (opcao != 0);
}

static void testarBst(BinaryTree<Integer, String> bst, List<Aluno> alunosPadrao) {
  IO.println("\n--- Teste BST ---");
  IO.println("get(10442043): " + bst.get(10442043));

  IO.println("put(10442039, \"Bugalhos\")");
  bst.put(10442039, "Bugalhos");
  IO.println("get(10442039): " + bst.get(10442039));

  IO.println("Alunos padrao:");
  for (Aluno a : alunosPadrao) {
    IO.println("  " + a);
  }

  IO.println("keys() antes do delete: " + bst.keys());
  IO.println("delete(10442039)");
  bst.delete(10442039);
  IO.println("get(10442039) apos delete: " + bst.get(10442039));
  IO.println("keys() apos delete: " + bst.keys());
}

static void testarAvl(AVLTree<Integer, String> avl) {
  IO.println("\n--- Teste AVL ---");
  IO.println("get(10442043): " + avl.get(10442043));

  IO.println("Inserindo chaves para testar balanceamento:");
  avl.put(10442039, "Bugalhos");
  avl.put(10442035, "Teste Rotacao");

  IO.println("get(10442039): " + avl.get(10442039));
  IO.println("keys() antes do delete: " + avl.keys());

  IO.println("delete(10442042)");
  avl.delete(10442042);
  IO.println("get(10442042) apos delete: " + avl.get(10442042));
  IO.println("keys() apos delete: " + avl.keys());
}

static void testarHuffman(HuffmanTree huffman, List<Aluno> alunosPadrao) {
  IO.println("\n--- Teste Huffman (BANANA) ---");
  String base = "BANANA";
  huffman.construir(base);

  String[] tabela = huffman.getTabelaCodigos();
  for (int c = 0; c < tabela.length; c++) {
    if (tabela[c] != null) {
      IO.println("  '" + (char) c + "' -> " + tabela[c]);
    }
  }

  String codificado = huffman.codificar(base);
  String decodificado = huffman.decodificar(codificado);
  IO.println("Original:     " + base + " (" + (base.length() * 8) + " bits ASCII)");
  IO.println("Codificado:   " + codificado + " (" + codificado.length() + " bits)");
  IO.println("Decodificado: " + decodificado);

  IO.println("\n--- Teste Huffman (Nomes dos Alunos) ---");
  StringBuilder sb = new StringBuilder();
  for (Aluno a : alunosPadrao) {
    sb.append(a.getNome()).append(";");
  }
  String textoAlunos = sb.toString();
  huffman.construir(textoAlunos);
  String bitsAlunos = huffman.codificar(textoAlunos);
  IO.println("Decodificado: " + huffman.decodificar(bitsAlunos));
  IO.println("Tamanho:      " + (textoAlunos.length() * 8) + " bits originais -> " + bitsAlunos.length() + " bits Huffman");
}

static void testarHashSc(HashTableSC<Integer, String> hashSc) {
  IO.println("\n--- Teste Hash (Encadeamento Separado) ---");
  IO.println("get(10442043): " + hashSc.get(10442043));

  hashSc.put(10442050, "Ana Silva");
  hashSc.put(10442057, "Bruno Costa");
  IO.println("Tamanho atual: " + hashSc.getSize());
  IO.println("get(10442050): " + hashSc.get(10442050));
  IO.println("get(10442057): " + hashSc.get(10442057));

  IO.println("Removido 10442050: " + hashSc.remove(10442050));
  IO.println("get(10442050) apos remover: " + hashSc.get(10442050));
  IO.println("get(10442057) ainda presente: " + hashSc.get(10442057));
  IO.println("Tamanho final: " + hashSc.getSize());
}

static void testarHashOa(HashTableOA<Integer, String> hashOa) {
  IO.println("\n--- Teste Hash (Enderecamento Aberto) ---");
  IO.println("get(10442042): " + hashOa.get(10442042));

  hashOa.put(10442050, "Ana Silva");
  hashOa.put(10442057, "Bruno Costa");
  IO.println("Tamanho atual: " + hashOa.getSize());
  IO.println("get(10442050): " + hashOa.get(10442050));
  IO.println("get(10442057): " + hashOa.get(10442057));

  // Remoção marca REMOVIDO para não quebrar a sondagem linear de chaves posteriores
  IO.println("Removido 10442050: " + hashOa.remove(10442050));
  IO.println("get(10442050) apos remover: " + hashOa.get(10442050));
  IO.println("get(10442057) apos remover anterior: " + hashOa.get(10442057));
  IO.println("Tamanho final: " + hashOa.getSize());
}
