import java.io.*;
import java.util.*;

public class Main {
    static class Produto {
        int codigo;
        String nome;
        int quantidade;
        double preco;

        Produto(int codigo, String nome, int quantidade, double preco) {
            this.codigo = codigo;
            this.nome = nome;
            this.quantidade = quantidade;
            this.preco = preco;
        }

        public String toString() {
            return codigo + " | " + nome + " | qtd: " + quantidade + " | R$ " + String.format("%.2f", preco);
        }

        String paraArquivo() {
            return codigo + ";" + nome + ";" + quantidade + ";" + preco;
        }
    }

    static final String ARQUIVO = "estoque.txt";
    static List<Produto> estoque = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        carregar();
        int opcao;
        do {
            System.out.println("\n=== CONTROLE DE ESTOQUE ===");
            System.out.println("1 - Listar produtos");
            System.out.println("2 - Cadastrar produto");
            System.out.println("3 - Entrada de estoque");
            System.out.println("4 - Saida de estoque");
            System.out.println("5 - Resumo do estoque");
            System.out.println("0 - Sair e salvar");
            System.out.print("Opcao: ");
            opcao = lerInt();
            switch (opcao) {
                case 1 -> listar();
                case 2 -> cadastrar();
                case 3 -> movimentar(true);
                case 4 -> movimentar(false);
                case 5 -> resumo();
                case 0 -> salvar();
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    static void listar() {
        if (estoque.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }
        estoque.forEach(System.out::println);
    }

    static void cadastrar() {
        System.out.print("Codigo: ");
        int codigo = lerInt();
        if (buscar(codigo) != null) {
            System.out.println("Ja existe um produto com esse codigo.");
            return;
        }
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Quantidade inicial: ");
        int qtd = lerInt();
        System.out.print("Preco: ");
        double preco = lerDouble();
        estoque.add(new Produto(codigo, nome, qtd, preco));
        System.out.println("Produto cadastrado!");
    }

    static void movimentar(boolean entrada) {
        System.out.print("Codigo do produto: ");
        Produto p = buscar(lerInt());
        if (p == null) {
            System.out.println("Produto nao encontrado.");
            return;
        }
        System.out.print("Quantidade: ");
        int qtd = lerInt();
        if (entrada) {
            p.quantidade += qtd;
        } else if (qtd > p.quantidade) {
            System.out.println("Quantidade maior que o estoque disponivel.");
            return;
        } else {
            p.quantidade -= qtd;
        }
        System.out.println("Estoque atualizado: " + p);
    }

    static void resumo() {
        int totalItens = estoque.stream().mapToInt(p -> p.quantidade).sum();
        double totalValor = estoque.stream().mapToDouble(p -> p.quantidade * p.preco).sum();
        System.out.println("Produtos cadastrados: " + estoque.size());
        System.out.println("Total de itens em estoque: " + totalItens);
        System.out.println("Valor total do estoque: R$ " + String.format("%.2f", totalValor));
        estoque.stream()
                .filter(p -> p.quantidade <= 5)
                .forEach(p -> System.out.println("ATENCAO - estoque baixo: " + p));
    }

    static Produto buscar(int codigo) {
        return estoque.stream().filter(p -> p.codigo == codigo).findFirst().orElse(null);
    }

    static void carregar() {
        File f = new File(ARQUIVO);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 4) {
                    estoque.add(new Produto(
                            Integer.parseInt(partes[0]), partes[1],
                            Integer.parseInt(partes[2]), Double.parseDouble(partes[3])));
                }
            }
            System.out.println("Estoque carregado de " + ARQUIVO + " (" + estoque.size() + " produtos).");
        } catch (Exception e) {
            System.out.println("Nao foi possivel carregar o estoque: " + e.getMessage());
        }
    }

    static void salvar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARQUIVO))) {
            for (Produto p : estoque) pw.println(p.paraArquivo());
            System.out.println("Estoque salvo em " + ARQUIVO + ". Ate mais!");
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    static int lerInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Digite um numero inteiro: ");
            sc.next();
        }
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }

    static double lerDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("Digite um numero: ");
            sc.next();
        }
        double v = sc.nextDouble();
        sc.nextLine();
        return v;
    }
}
