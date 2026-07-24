import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

public class Estoque {
    public static void main(String[] args) {

        ArrayList<Produto> produtos = new ArrayList<>();
        Scanner leitor = new Scanner(System.in);
        leitor.useLocale(Locale.US);

        int opcao = 1;

        while (opcao != 0) {

            System.out.println("===== ESTOQUE =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Atualizar estoque");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção");

            opcao = leitor.nextInt();

            if (opcao == 1) {

                Produto produto1 = new Produto();

                System.out.println("Digite o código:");
                produto1.codigo = leitor.nextInt();

                leitor.nextLine(); // limpa o enter

                System.out.println("Digite o nome:");
                produto1.nome = leitor.nextLine();

                System.out.println("Digite o preço:");
                String precoTexto = leitor.nextLine();
                produto1.preco = Double.parseDouble(precoTexto.replace(",","."));

                System.out.println("Digite a quantidade:");
                produto1.quantidade = leitor.nextInt();

                produtos.add(produto1);

                produto1.mostrarProduto();

            } else if (opcao == 2) {
                for (int i = 0; i < produtos.size(); i++) {
                    produtos.get(i).mostrarProduto();
                }
            } else if (opcao == 3) {
                System.out.println("Digite o código do produto:");
                int codigoBusca = leitor.nextInt();

                boolean encontrado = false;

                for (int i = 0; i < produtos.size(); i++) {
                    if (produtos.get(i).codigo == codigoBusca) {
                        produtos.get(i).mostrarProduto();
                        encontrado = true;
                        break;

                    }
                }
                if (!encontrado) {
                    System.out.println("Produto não encontrado");
                }
            } else if (opcao == 4) {
                System.out.println("Digite o código do produto que deseja remover");
                int codigoRemover = leitor.nextInt();

                boolean removido = false;

                for (int i = 0; i < produtos.size(); i++) {
                    if (produtos.get(i).codigo == codigoRemover) {
                        produtos.remove(i);
                        System.out.println("Produto removido com sucesso!");
                        removido = true;
                        break;
                    }
                }
                if (!removido) {
                    System.out.println("Produto não encontrado");
                }
            } else if (opcao == 5) {
                System.out.println("Digite o código do produto:");
                int codigoAtualizar = leitor.nextInt();

                boolean encontrado = false;

                for (int i = 0; i < produtos.size(); i++) {
                    if (produtos.get(i).codigo == codigoAtualizar) {

                        encontrado = true;

                        leitor.nextLine(); // limpar o enter

                        System.out.println("Novo nome:");
                        String novoNome = leitor.nextLine();

                        System.out.println("Novo preço:");
                        String novoPrecoTexto = leitor.nextLine();
                        double novoPreco = Double.parseDouble(novoPrecoTexto.replace(",","."));

                        System.out.println("Nova quantidade:");
                        int novaQuantidade = leitor.nextInt();

                        produtos.get(i).nome = novoNome;
                        produtos.get(i).preco = novoPreco;
                        produtos.get(i).quantidade = novaQuantidade;

                        System.out.println("Código atualizado com sucesso!");
                        break;
                    }
                }
                if (!encontrado) {
                    System.out.println("Produto não encontrado");
                }
            }

        }

        leitor.close();
    }

}


class Produto {

    int codigo;
    String nome;
    double preco;
    int quantidade;

    void mostrarProduto() {
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
    }
}