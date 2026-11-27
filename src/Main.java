import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //Produto é o tipo da variável, p1 é seu nome, = realiza a atribuição, new cria o objeto e Produto(...) chama seu construtor.
        Produto p1 = new Produto(1, "Mouse Logitech", 89.90, 15);
        Produto p2 = new Produto(2, "Teclado mecânico", 150.00, 10);
        Produto p3 = new Produto(3, "HeadSet Redragon", 200.00, 10);
        Produto p4 = new Produto(4, "WebCam", 300.00, 12);

        Estoque estoque = new Estoque();

        estoque.adicionarProduto(p1);
        estoque.adicionarProduto(p2);
        estoque.adicionarProduto(p3);
        estoque.adicionarProduto(p4);

        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar item");
            System.out.println("2 - Listar itens");
            System.out.println("3 - Listar por ID");
            System.out.println("4 - Buscar por nome");
            System.out.println("5 - Atualizar preço");
            System.out.println("6 - Entrada/Saída de produtos");
            System.out.println("7 - Retirar item do menu");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = in.nextInt();
            in.nextLine();
            switch (opcao) {
                case 1:
                    cadastrarProduto(estoque, in);
                    break;
                case 2:
                    estoque.listarProdutos();
                    break;
                case 3:
                    buscarPorId(estoque,  in);
                    break;
                case 4:
                    buscarPorNome(estoque, in);
                    break;
                case 5:
                    atualizarPreco(estoque, in);
                    break;
                case 6:
                    System.out.println("Voce escolheu a opção 6");
                    break;
                case 7:
                    System.out.println("Voce escolheu a opção 7");
                    break;
                case 0:
                    System.out.println("Saindo do sistema... até logo!");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 0);
    }

    public static void cadastrarProduto(Estoque estoque, Scanner in) {
        System.out.println("Digite o id do novo produto: ");
        int novoId = in.nextInt();
        in.nextLine();

        System.out.println("Digite o nome do novo produto: ");
        String novoNome = in.nextLine();

        System.out.print("Digite o preço do novo produto: ");
        double novoPreco = in.nextDouble();

        System.out.print("Digite a quantidade do novo produto: ");
        int novaQuantidade = in.nextInt();

        Produto novoProduto = new Produto(novoId, novoNome, novoPreco, novaQuantidade);
        estoque.adicionarProduto(novoProduto);
    }

    public static void buscarPorId(Estoque estoque, Scanner in){
        System.out.print("Digite o id do produto que deseja: ");
        int idBuscado = in.nextInt();
        Produto encontrado = estoque.buscarProdutoporId(idBuscado);
        if (encontrado != null) {
            System.out.println("Produto encontrado: " + encontrado.getNome());
            System.out.println("Preço: " + encontrado.getPreco());
            System.out.println("Quantidade: " + encontrado.getQuantidade());
        } else {
            System.out.println("Produto não encontrado! ");
        }
    }

    public static void buscarPorNome(Estoque estoque, Scanner in){
        System.out.println("Digite o nome do produto que deseja: ");
        String nomeBuscado = in.nextLine();
        ArrayList<Produto> encontrados = estoque.buscarProdutosPorNome(nomeBuscado);
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum produto encontrado com esse nome! ");
            return;
        }
        for(int i = 0;i <encontrados.size();i++) {
            Produto produto = encontrados.get(i);
            System.out.println((i + 1) + "-" + produto.getNome());
        }
    }

    public static void atualizarPreco(Estoque estoque, Scanner in) {
        System.out.println("Digite o ID do produto para atualizar o preço: ");
        int id = in.nextInt();
        System.out.println("Digite o novo preço do produto selecionado: ");
        double novoPreco = in.nextDouble();
        Produto encontrado = estoque.buscarProdutoporId(id);
        if (encontrado != null) {
            estoque.AtualizarPrecoPorId(id, novoPreco);
            System.out.println("Preço atualizado com sucesso! ");
        } else {
            System.out.println("Produto não encontrado! ");
        }
    }
}




