import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

void main(String[] args) throws IOException {
  String tree = null;
  Path filePath = null;

  for (int i = 0; i < args.length; i++) {
    switch (args[i]) {
      case "--tree" -> {
        if (i + 1 >= args.length) throw new IllegalArgumentException("Faltou valor apos --tree");
        tree = args[++i].toLowerCase();
      }
      case "--file" -> {
        if (i + 1 >= args.length) throw new IllegalArgumentException("Faltou valor apos --file");
        filePath = Path.of(args[++i]);
      }
      default -> throw new IllegalArgumentException("Flag desconhecida: " + args[i]);
    }
  }

  if (tree == null || filePath == null) {
    throw new IllegalArgumentException("Uso: --tree <tipo> --file <arquivo>");
  }

  List<String> lines = Files.readAllLines(filePath);

  switch (tree) {
    case "avl" -> runAvl(lines);
    case "rb"  -> runRb(lines);
    case "b"   -> runB(lines);
    case "bst" -> runBst(lines);
    default    -> throw new IllegalArgumentException("Arvore nao suportada: " + tree);
  }
}

void runAvl(List<String> lines) {
  IO.println("AVL (" + lines.size() + " linhas)");
}

void runRb(List<String> lines) {
  IO.println("RB (" + lines.size() + " linhas)");
}

void runB(List<String> lines) {
  IO.println("B (" + lines.size() + " linhas)");
}

void runBst(List<String> lines) {
  IO.println("BST (" + lines.size() + " linhas)");
}