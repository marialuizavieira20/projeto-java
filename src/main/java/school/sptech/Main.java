package school.sptech;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final LivroDAO dao = new LivroDAO();

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Buscar (título ou autor)");
            System.out.println("0 - Sair");
            op = lerInt("Opção: ");
            try {
                switch (op) {
                    case 1 -> cadastrar();
                    case 2 -> imprimir(dao.listar());
                    case 3 -> imprimir(dao.buscar(ler("Termo de busca: ")));
                    case 0 -> System.out.println("Até mais!");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (op != 0);
    }

    private static void cadastrar() throws Exception {
        System.out.println("Tipo: 1-Romance  2-Suspense  3-Fantasia");
        int tipo = lerInt("Tipo: ");
        String titulo = ler("Título: ");
        String autor = ler("Autor: ");
        int ano = lerInt("Ano de publicação: ");

        Livro l;
        switch (tipo) {
            case 1 -> l = new Romance(titulo, autor, ano, ler("Subgênero: "));
            case 2 -> l = new Suspense(titulo, autor, ano, lerInt("Nível de tensão (1-5): "));
            case 3 -> l = new Fantasia(titulo, autor, ano, ler("Universo: "));
            default -> { System.out.println("Tipo inválido."); return; }
        }
        dao.inserir(l);
        System.out.println("Livro cadastrado com id " + l.getId());
    }

    private static void imprimir(List<Livro> livros) {
        if (livros.isEmpty()) System.out.println("Nenhum livro encontrado.");
        else livros.forEach(System.out::println);
    }

    private static String ler(String msg) {
        System.out.print(msg);
        return in.nextLine().trim();
    }

    private static int lerInt(String msg) {
        while (true) {
            try { return Integer.parseInt(ler(msg)); }
            catch (NumberFormatException e) { System.out.println("Digite um número válido."); }
        }
    }
}
